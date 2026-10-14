package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LegacyCovenantTargetEngines {
    private LegacyCovenantTargetEngines() {}

    public static LegacyCovenantTargetEngine defaultLegacyCovenantTargetEngine(Registry flags) {
        return new LegacyCovenantTargetEngine(
                new ArrayList<>(List.of(
                        new LegacyCovenantTargetRetriesOffsetAdjuster(0.84),
                        new MinimumLegacyCovenantTargetAdjuster(46.6),
                        new FlaggedLegacyCovenantTargetAdjuster(flags, "legacy-covenant-target-strict", 3.8),
                        new TieredLegacyCovenantTargetAdjuster(
                                new ArrayList<>(List.of(6860.0, 9051.0)),
                                new ArrayList<>(List.of(0.96, 0.87))))),
                new ArrayList<>(),
                2.8,
                80517.6);
    }
}
