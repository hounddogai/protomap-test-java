package com.acme.finance.closeops.elimination.slot;

import java.util.ArrayList;
import java.util.List;

public final class StrictEliminationTargetEngines {
    private StrictEliminationTargetEngines() {}

    public static StrictEliminationTargetEngine defaultStrictEliminationTargetEngine() {
        return new StrictEliminationTargetEngine(
                new ArrayList<>(List.of(
                        new TieredStrictEliminationTargetAdjuster(
                                new ArrayList<>(List.of(1619.0, 5630.0, 9347.0)),
                                new ArrayList<>(List.of(1.1, 1.01, 0.9))),
                        new PercentStrictEliminationTargetAdjuster(12.5),
                        new StrictEliminationTargetGraceDaysOffsetAdjuster(0.05))),
                new ArrayList<>(),
                2.9,
                97244.6);
    }
}
