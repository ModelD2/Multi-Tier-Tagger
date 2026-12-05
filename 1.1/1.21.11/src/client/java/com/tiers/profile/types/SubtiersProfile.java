package com.tiers.profile.types;

import com.tiers.misc.Mode;
import com.tiers.profile.GameMode;
import net.minecraft.resources.Identifier;

public class SubtiersProfile extends SuperProfile {
    public static final Identifier SUBTIERS_IMAGE = Identifier.fromNamespaceAndPath("minecraft", "textures/subtiers_logo.png");

    public SubtiersProfile(String apiUrl, String uuid, String extra) {
        super();
        addGamemodes();
        buildRequest(apiUrl, uuid, extra);
    }

    public SubtiersProfile(String json) {
        super();
        addGamemodes();
        parseJson(json);
    }

    private void addGamemodes() {
        gameModes.add(new GameMode(Mode.SUBTIERS_VANILLA, "vanilla"));
        gameModes.add(new GameMode(Mode.SUBTIERS_UHC, "uhc"));
        gameModes.add(new GameMode(Mode.SUBTIERS_POT, "pot"));
        gameModes.add(new GameMode(Mode.SUBTIERS_NETH_POT, "neth_pot"));
        gameModes.add(new GameMode(Mode.SUBTIERS_SMP, "smp"));
        gameModes.add(new GameMode(Mode.SUBTIERS_SWORD, "sword"));
        gameModes.add(new GameMode(Mode.SUBTIERS_AXE, "axe"));
        gameModes.add(new GameMode(Mode.SUBTIERS_MACE, "mace"));
        gameModes.add(new GameMode(Mode.SUBTIERS_SPEAR, "spear"));
    }
}
