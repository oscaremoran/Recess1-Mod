package recess1;

import mindustry.mod.Mod;
import mindustry.content.UnitTypes;

public class RecessMod extends Mod {
    @Override
    public void init() {
        UnitTypes.dagger.health = 800f; // Default: 180
        UnitTypes.dagger.weapons.each(weapon -> {
            weapon.bullet.damage = 1000f; // Default: 12
        });
    }
}