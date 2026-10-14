package com.acme.finance.closeops.elimination.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingEliminationExceptionEngines {
    private PendingEliminationExceptionEngines() {}

    public static PendingEliminationExceptionEngine defaultPendingEliminationExceptionEngine() {
        return new PendingEliminationExceptionEngine(
                new ArrayList<>(List.of(
                        new PercentPendingEliminationExceptionAdjuster(3.8),
                        new CapPendingEliminationExceptionAdjuster(37317.0),
                        new TieredPendingEliminationExceptionAdjuster(
                                new ArrayList<>(List.of(3296.0, 7420.0, 8689.0)),
                                new ArrayList<>(List.of(0.84, 0.87, 1.05))),
                        new PendingEliminationExceptionBatchSizeOffsetAdjuster(1.99),
                        new TitlePendingEliminationExceptionAdjuster(
                                new HashMap<>(Map.of("south", 1.01, "online", 0.78, "north", 0.77))),
                        new MinimumPendingEliminationExceptionAdjuster(45.1))),
                new ArrayList<>(),
                2.9,
                77598.9);
    }
}
