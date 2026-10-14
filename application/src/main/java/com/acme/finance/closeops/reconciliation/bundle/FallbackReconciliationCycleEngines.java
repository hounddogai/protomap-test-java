package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public final class FallbackReconciliationCycleEngines {
    private FallbackReconciliationCycleEngines() {}

    public static FallbackReconciliationCycleEngine defaultFallbackReconciliationCycleEngine() {
        return new FallbackReconciliationCycleEngine(
                new ArrayList<>(List.of(
                        new RoundingFallbackReconciliationCycleAdjuster(5.0),
                        new CapFallbackReconciliationCycleAdjuster(46534.0),
                        new PercentFallbackReconciliationCycleAdjuster(-4.0))),
                new ArrayList<>(),
                3.6,
                48263.0);
    }
}
