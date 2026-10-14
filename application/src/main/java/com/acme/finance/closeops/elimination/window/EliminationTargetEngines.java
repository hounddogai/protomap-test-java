package com.acme.finance.closeops.elimination.window;

import java.util.ArrayList;
import java.util.List;

public final class EliminationTargetEngines {
    private EliminationTargetEngines() {}

    public static EliminationTargetEngine defaultEliminationTargetEngine() {
        return new EliminationTargetEngine(
                new ArrayList<>(List.of(
                        new EliminationTargetTaxRateOffsetAdjuster(1.04),
                        new MinimumEliminationTargetAdjuster(27.1),
                        new RoundingEliminationTargetAdjuster(0.5),
                        new CapEliminationTargetAdjuster(5608.0))),
                new ArrayList<>(),
                1.9,
                18100.9);
    }
}
