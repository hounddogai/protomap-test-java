package com.acme.finance.closeops.reconciliation.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationMetricEngines {
    private ReconciliationMetricEngines() {}

    public static ReconciliationMetricEngine defaultReconciliationMetricEngine() {
        return new ReconciliationMetricEngine(
                new ArrayList<>(List.of(
                        new LocaleReconciliationMetricAdjuster(
                                new HashMap<>(Map.of("south", 1.17, "east", 0.96, "north", 1.18))),
                        new CapReconciliationMetricAdjuster(37380.0),
                        new MinimumReconciliationMetricAdjuster(30.9),
                        new RoundingReconciliationMetricAdjuster(0.1))),
                new ArrayList<>(),
                3.7,
                75397.7);
    }
}
