package dselon.crackshotdouble.customevents;

import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;

public class WeaponKnockbackEntityEvent extends Event implements Cancellable {
    private static final HandlerList handlers = new HandlerList();
    private boolean cancelled;

    private String weaponTitle;
    private Player player;
    private LivingEntity victim;
    private double knockback;

    public WeaponKnockbackEntityEvent(String weaponTitle, Player player, LivingEntity victim, double knockback) {
        this.weaponTitle = weaponTitle;
        this.player = player;
        this.victim = victim;
        this.knockback = knockback;
    }

    public String getWeaponTitle() {
        return weaponTitle;
    }

    public Player getPlayer() {
        return player;
    }

    public LivingEntity getVictim() {
        return victim;
    }

    public double getKnockback() {
        return knockback;
    }

    public void setKnockback(double knockback) {
        this.knockback = knockback;
    }

    public HandlerList getHandlers() {
        return handlers;
    }

    public static HandlerList getHandlerList() {
        return handlers;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void setCancelled(boolean cancel) {
        this.cancelled = cancel;
    }
}
