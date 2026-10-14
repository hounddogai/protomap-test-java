package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class TieredNexusProfileEngines {
    private TieredNexusProfileEngines() {}

    public static TieredNexusProfileEngine defaultTieredNexusProfileEngine(Registry flags) {
        return new TieredNexusProfileEngine(
                new ArrayList<>(List.of(
                        new TieredNexusProfilePrincipalOffsetAdjuster(0.75),
                        new MinimumTieredNexusProfileAdjuster(16.4),
                        new CapTieredNexusProfileAdjuster(14324.0),
                        new FlaggedTieredNexusProfileAdjuster(flags, "tiered-nexus-profile-pending", -7.6),
                        new PercentTieredNexusProfileAdjuster(23.7),
                        new TieredTieredNexusProfileAdjuster(
                                new ArrayList<>(List.of(3375.0, 6979.0)),
                                new ArrayList<>(List.of(1.13, 0.98))))),
                new ArrayList<>(),
                0.8,
                24462.4);
    }
}
