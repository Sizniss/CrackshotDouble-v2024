package dselon.crackshotdouble;

import com.shampaggon.crackshot.CSUtility;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.HashMap;

public final class CrackshotDouble extends JavaPlugin {

    public static CrackshotDouble plugin;

    public static HashMap<String, Boolean> gravityMap = new HashMap<String, Boolean>();
    public static HashMap<String, Double> damageMap = new HashMap<String, Double>();
    public static HashMap<String, Double> knockbackMap = new HashMap<String, Double>();
    public static HashMap<String, Boolean> explosionWhetherMap = new HashMap<String, Boolean>();
    public static HashMap<String, Integer> explosionDelayMap = new HashMap<String, Integer>();
    public static HashMap<String, Double> explosionDamageMap = new HashMap<String, Double>();
    public static HashMap<String, Double> explosionKnockbackMap = new HashMap<String, Double>();
    public static HashMap<String, Double> headshotDamageMap = new HashMap<String, Double>();
    public static HashMap<String, Double> headshotKnockbackMap = new HashMap<String, Double>();
    public static HashMap<String, Double> backstepDamageMap = new HashMap<String, Double>();
    public static HashMap<String, Double> backstepKnockbackMap = new HashMap<String, Double>();
    public static HashMap<String, Double> criticalChanceMap = new HashMap<String, Double>();
    public static HashMap<String, Double> criticalDamageMap = new HashMap<String, Double>();
    public static HashMap<String, Double> criticalKnockbackMap = new HashMap<String, Double>();

    @Override
    public void onEnable() {
        // Plugin startup logic
        plugin = this;

        Bukkit.getPluginManager().registerEvents(new Events(), plugin); // 이벤트 등록

        loadValue();
    }

    private void loadValue() {
        File folder = new File(new CSUtility().getHandle().plugin.getDataFolder(), "weapons");
        File[] files = folder.listFiles();

        for (File file : files) {
            YamlConfiguration config = YamlConfiguration.loadConfiguration(file);
            for (String key : config.getKeys(false)) {
                String path;

                path = String.valueOf(key) + ".Double.Gravity";
                if (config.getKeys(true).contains(path)) {
                    gravityMap.put(key, Boolean.valueOf(config.getBoolean(path)));
                }
                else {
                    gravityMap.put(key, Boolean.valueOf(true));
                }

                path = String.valueOf(key) + ".Double.Damage";
                if (config.getKeys(true).contains(path)) {
                    damageMap.put(key, Double.valueOf(config.getDouble(path)));
                }
                else {
                    damageMap.put(key, Double.valueOf(0));
                }

                path = String.valueOf(key) + ".Double.Knockback";
                if (config.getKeys(true).contains(path)) {
                    knockbackMap.put(key, Double.valueOf(config.getDouble(path)));
                }
                else {
                    knockbackMap.put(key, Double.valueOf(0));
                }

                path = String.valueOf(key) + ".Explosions.Enable";
                if (config.getKeys(true).contains(path)) {
                    explosionWhetherMap.put(key, Boolean.valueOf(config.getBoolean(path)));
                }
                else {
                    explosionWhetherMap.put(key, Boolean.valueOf(false));
                }

                path = String.valueOf(key) + ".Explosions.Explosion_Delay";
                if (config.getKeys(true).contains(path)) {
                    explosionDelayMap.put(key, Integer.valueOf(config.getInt(path)));
                }
                else {
                    explosionDelayMap.put(key, Integer.valueOf(0));
                }

                path = String.valueOf(key) + ".Double.Explosion_Damage";
                if (config.getKeys(true).contains(path)) {
                    explosionDamageMap.put(key, Double.valueOf(config.getDouble(path)));
                }
                else {
                    explosionDamageMap.put(key, Double.valueOf(0));
                }

                path = String.valueOf(key) + ".Double.Explosion_Knockback";
                if (config.getKeys(true).contains(path)) {
                    explosionKnockbackMap.put(key, Double.valueOf(config.getDouble(path)));
                }
                else {
                    explosionKnockbackMap.put(key, Double.valueOf(0));
                }

                path = String.valueOf(key) + ".Double.Headshot_Damage";
                if (config.getKeys(true).contains(path)) {
                    headshotDamageMap.put(key, Double.valueOf(config.getDouble(path)));
                }
                else {
                    headshotDamageMap.put(key, Double.valueOf(0));
                }

                path = String.valueOf(key) + ".Double.Headshot_Knockback";
                if (config.getKeys(true).contains(path)) {
                    headshotKnockbackMap.put(key, Double.valueOf(config.getDouble(path)));
                }
                else {
                    headshotKnockbackMap.put(key, Double.valueOf(0));
                }

                path = String.valueOf(key) + ".Double.Backstep_Damage";
                if (config.getKeys(true).contains(path)) {
                    backstepDamageMap.put(key, Double.valueOf(config.getDouble(path)));
                }
                else {
                    backstepDamageMap.put(key, Double.valueOf(0));
                }

                path = String.valueOf(key) + ".Double.Backstep_Knockback";
                if (config.getKeys(true).contains(path)) {
                    backstepKnockbackMap.put(key, Double.valueOf(config.getDouble(path)));
                }
                else {
                    backstepKnockbackMap.put(key, Double.valueOf(0));
                }

                path = String.valueOf(key) + ".Double.Critical_Chance";
                if (config.getKeys(true).contains(path)) {
                    criticalChanceMap.put(key, Double.valueOf(config.getDouble(path)));
                }
                else {
                    criticalChanceMap.put(key, Double.valueOf(0));
                }

                path = String.valueOf(key) + ".Double.Critical_Damage";
                if (config.getKeys(true).contains(path)) {
                    criticalDamageMap.put(key, Double.valueOf(config.getDouble(path)));
                }
                else {
                    criticalDamageMap.put(key, Double.valueOf(0));
                }

                path = String.valueOf(key) + ".Double.Critical_Knockback";
                if (config.getKeys(true).contains(path)) {
                    criticalKnockbackMap.put(key, Double.valueOf(config.getDouble(path)));
                }
                else {
                    criticalKnockbackMap.put(key, Double.valueOf(0));
                }
            }
        }
    }

}
