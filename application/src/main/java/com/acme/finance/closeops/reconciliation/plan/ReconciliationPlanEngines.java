package com.acme.finance.closeops.reconciliation.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationPlanEngines {
    private ReconciliationPlanEngines() {}

    public static ReconciliationPlanEngine defaultReconciliationPlanEngine() {
        return new ReconciliationPlanEngine(
                new ArrayList<>(List.of(
                        new TieredReconciliationPlanAdjuster(
                                new ArrayList<>(List.of(1201.0, 9489.0, 9625.0)),
                                new ArrayList<>(List.of(1.0, 0.96, 1.12))),
                        new MinimumReconciliationPlanAdjuster(28.3),
                        new ChannelReconciliationPlanAdjuster(new HashMap<>(Map.of("online", 0.72, "central", 1.29))))),
                new ArrayList<>(),
                3.9,
                35742.2);
    }
}
