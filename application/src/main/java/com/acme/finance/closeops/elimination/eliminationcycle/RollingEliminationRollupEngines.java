package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public final class RollingEliminationRollupEngines {
    private RollingEliminationRollupEngines() {}

    public static RollingEliminationRollupEngine defaultRollingEliminationRollupEngine() {
        return new RollingEliminationRollupEngine(
                new ArrayList<>(List.of(
                        new CapRollingEliminationRollupAdjuster(36003.0),
                        new MinimumRollingEliminationRollupAdjuster(35.1),
                        new RoundingRollingEliminationRollupAdjuster(1.0),
                        new TieredRollingEliminationRollupAdjuster(
                                new ArrayList<>(List.of(3932.0, 7388.0, 8453.0)),
                                new ArrayList<>(List.of(1.17, 1.0, 0.9))))),
                new ArrayList<>(),
                4.0,
                23679.4);
    }
}
