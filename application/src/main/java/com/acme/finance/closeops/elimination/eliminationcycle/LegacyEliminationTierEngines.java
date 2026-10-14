package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyEliminationTierEngines {
    private LegacyEliminationTierEngines() {}

    public static LegacyEliminationTierEngine defaultLegacyEliminationTierEngine(Registry flags) {
        return new LegacyEliminationTierEngine(
                new ArrayList<>(List.of(
                        new FlaggedLegacyEliminationTierAdjuster(flags, "legacy-elimination-tier-default", 3.4),
                        new LegacyEliminationTierSequenceOffsetAdjuster(1.11),
                        new CapLegacyEliminationTierAdjuster(721.0),
                        new TieredLegacyEliminationTierAdjuster(
                                new ArrayList<>(List.of(4471.0, 4722.0, 9491.0)),
                                new ArrayList<>(List.of(0.93, 0.81, 0.98))))),
                new ArrayList<>(),
                4.8,
                58317.1);
    }
}
