package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryEliminationCycleEngines {
    private PrimaryEliminationCycleEngines() {}

    public static PrimaryEliminationCycleEngine defaultPrimaryEliminationCycleEngine() {
        return new PrimaryEliminationCycleEngine(
                new ArrayList<>(List.of(
                        new MinimumPrimaryEliminationCycleAdjuster(12.0),
                        new RoundingPrimaryEliminationCycleAdjuster(0.1),
                        new TieredPrimaryEliminationCycleAdjuster(
                                new ArrayList<>(List.of(7045.0, 8227.0, 8762.0)),
                                new ArrayList<>(List.of(1.1, 0.92, 0.98))),
                        new PrimaryEliminationCycleFxRateOffsetAdjuster(1.62))),
                new ArrayList<>(),
                3.5,
                62146.7);
    }
}
