package dselon.crackshotdouble;

import com.shampaggon.crackshot.CSDirector;
import com.shampaggon.crackshot.CSUtility;
import com.shampaggon.crackshot.events.WeaponDamageEntityEvent;
import com.shampaggon.crackshot.events.WeaponShootEvent;
import dselon.crackshotdouble.customevents.WeaponKnockbackEntityEvent;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.scoreboard.Team;
import org.bukkit.util.Vector;

import java.util.HashMap;

import static dselon.crackshotdouble.CrackshotDouble.*;

public class Events implements Listener {

    HashMap<Entity, Boolean> isArrow = new HashMap<Entity, Boolean>();
    HashMap<Entity, Boolean> isAttacked = new HashMap<Entity, Boolean>();

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent event) {
        if (!event.getPlayer().hasPermission("crackshotdouble.op")) { // 권한이 없을 경우
            return; // 함수 반환
        }

        String message = event.getMessage();
        if ((message.startsWith("/shot") || message.startsWith("/crackshot")
                || message.startsWith("/cra") || message.startsWith("/cs"))
                && message.endsWith("reload")) {
            Bukkit.getPluginManager().disablePlugin(plugin); // 플러그인 비활성화
            Bukkit.getPluginManager().enablePlugin(plugin); // 플러그인 활성화
        }
    }

    // 무기 발사 이벤트
    @EventHandler
    private void WeaponShootEvent(WeaponShootEvent event) {
        String weaponTitle = event.getWeaponTitle();

        if (event.getProjectile() == null) {
            return;
        }
        Entity projectile = event.getProjectile();
        
        projectile.setGravity(gravityMap.get(weaponTitle)); // 투사체 중력 설정
    }

    // 무기 데미지 엔티티 이벤트
    @EventHandler
    private void WeaponDamageEntityEvent(WeaponDamageEntityEvent event) {
        String weaponTitle = event.getWeaponTitle();
        double damage = 0;
        double knockback = 0;

        if (!weaponTitle.equals(new CSUtility().getWeaponTitle(event.getPlayer().getItemInHand()))) { // 에너지 무기 버그 방지
            event.setCancelled(true);
            return;
        }

        if (!(event.getVictim() instanceof LivingEntity)) { // 피해자가 생체 엔티티가 아닐 경우
            return;
        }
        
        if (event.getDamager() == null
                || (event.getDamager() != null
                && event.getDamager().getType() != EntityType.PRIMED_TNT)) { // 공격한 엔티티 타입이 없거나 TNT가 아닐 경우
            damage += damageMap.get(weaponTitle); // 데미지
            knockback += knockbackMap.get(weaponTitle); // 넉백
        }

        if (explosionWhetherMap.get(weaponTitle)) {
            if (event.getDamager() != null) {
                if (event.getDamager().getType() == EntityType.ARROW) { // 공격한 엔티티 타입이 화살일 경우

                    isArrow.put(event.getVictim(), true); // 화살 여부 맵에 추가

                    Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, () -> { // 폭발 지연 시간이 지난 후
                        isArrow.remove(event.getVictim()); // 화살 여부 맵에서 제거
                    }, explosionDelayMap.get(weaponTitle) + 2);

                }
                else if (event.getDamager().getType() == EntityType.PRIMED_TNT) { // 공격한 엔티티 타입이 TNT일 경우

                    if (isArrow.containsKey(event.getVictim())) { // 피해자가 화살 여부 맵에 포함되어 있을 경우
                        if (!isAttacked.containsKey(event.getVictim())) { // 피해자가 공격 받음 여부 맵에 포함되어 있지 않을 경우

                            isAttacked.put(event.getVictim(), true); // 공격 받음 여부 맵에 추가

                            Bukkit.getScheduler().scheduleSyncDelayedTask(plugin, () -> {
                                isAttacked.remove(event.getVictim()); // 공격 받음 여부 맵에서 제거
                            }, 1L);

                        }
                        else { // 피해자가 공격 받음 여부 맵에 포함되어 있을 경우
                            event.setCancelled(true);
                            return;
                        }
                    }
                    
                }
            }
        }

        if (event.isHeadshot()) { // 헤드샷일 경우
            damage += headshotDamageMap.get(weaponTitle); // 헤드샷 추가 데미지
            knockback += headshotKnockbackMap.get(weaponTitle); // 헤드샷 추가 넉백
        }

        if (event.isBackstab()) { // 백스텝일 경우
            damage += backstepDamageMap.get(weaponTitle); // 백스텝 추가 데미지
            knockback += backstepKnockbackMap.get(weaponTitle); // 백스텝 추가 넉백
        }

        Double probability = Math.random();
        Double chance = criticalChanceMap.get(weaponTitle);
        if (chance >= probability && probability >= 0) { // 크리티컬일 경우
            damage += criticalDamageMap.get(weaponTitle); // 크리티컬 추가 데미지
            knockback += criticalKnockbackMap.get(weaponTitle); // 크리티컬 추가 넉백
        }

        boolean isExplosion = true;
        if (event.getDamager() == null) { // 공격한 엔티티 타입이 없을 경우
            isExplosion = false;
        }
        if (event.getDamager() != null
                && event.getDamager().getType() != EntityType.PRIMED_TNT) { // 공격한 엔티티 타입이 TNT가 아닐 경우
            isExplosion = false;
        }
        if (event.getVictim() == event.getPlayer()) { // 피해자와 가해자가 같은 플레이어일 경우
            return;
        }

        Team victimTeam = Bukkit.getScoreboardManager().getMainScoreboard().getEntryTeam(event.getVictim().getName());
        Team attackerTeam = Bukkit.getScoreboardManager().getMainScoreboard().getEntryTeam(event.getPlayer().getName());
        /*
        Team victimTeam = null;
        Team attackerTeam = null;
        if (event.getVictim().getType() == EntityType.PLAYER) {
            if (((Player) event.getVictim()).getScoreboard() != null) {
                victimTeam = ((Player) event.getVictim()).getScoreboard().getEntryTeam(event.getVictim().getName());
            }
        }
        if (event.getPlayer().getType() == EntityType.PLAYER) {
            if (event.getPlayer().getScoreboard() != null) {
                attackerTeam = event.getPlayer().getScoreboard().getEntryTeam(event.getPlayer().getName());
            }
        }
         */
        if (victimTeam != null && attackerTeam != null) {
            if (victimTeam.equals(attackerTeam)) {
                if (!victimTeam.allowFriendlyFire()) {
                    return;
                }
            }
        }
        if (isExplosion) { // 폭발 피해일 경우
            damage += explosionDamageMap.get(weaponTitle); // 폭발 추가 데미지
            knockback += explosionKnockbackMap.get(weaponTitle); // 폭발 추가 넉백
        }


        if (!event.isCancelled()) { // 이벤트가 취소되지 않았을 경우
            event.setDamage(damage); // 데미지 설정

            // WeaponKnockbackEntityEvent 이벤트 호출
            WeaponKnockbackEntityEvent weaponKnockbackEntityEvent = new WeaponKnockbackEntityEvent(weaponTitle, event.getPlayer(), (LivingEntity) event.getVictim(), knockback);
            Bukkit.getPluginManager().callEvent(weaponKnockbackEntityEvent);
            if (!weaponKnockbackEntityEvent.isCancelled()) {
                // 넉백 설정
                CSDirector handle = new CSUtility().getHandle();
                Vector vector = handle.csminion.getAlignedDirection(weaponKnockbackEntityEvent.getPlayer().getLocation(), weaponKnockbackEntityEvent.getVictim().getLocation());
                vector = vector.multiply((weaponKnockbackEntityEvent.getKnockback() - 1.5) * 0.1);
                vector.setX(Double.isFinite(vector.getX()) ? vector.getX() : 0.1);
                vector.setY(Double.isFinite(vector.getY()) ? vector.getY() : 0.1);
                vector.setZ(Double.isFinite(vector.getZ()) ? vector.getZ() : 0.1);
                weaponKnockbackEntityEvent.getVictim().setVelocity(vector);
            }
        }
    }

}
