package com.acme.finance.closeops.reconciliation.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationWindowEngines {
    private ReconciliationWindowEngines() {}

    public static ReconciliationWindowEngine defaultReconciliationWindowEngine() {
        return new ReconciliationWindowEngine(
                new ArrayList<>(List.of(
                        new RoundingReconciliationWindowAdjuster(0.05),
                        new ReconciliationWindowBudgetOffsetAdjuster(0.85),
                        new LabelReconciliationWindowAdjuster(
                                new HashMap<>(Map.of("online", 1.27, "central", 1.04, "north", 0.79))),
                        new TieredReconciliationWindowAdjuster(
                                new ArrayList<>(List.of(5992.0, 8113.0, 8234.0)),
                                new ArrayList<>(List.of(1.05, 1.0, 1.05))),
                        new PercentReconciliationWindowAdjuster(-18.9))),
                new ArrayList<>(),
                3.4,
                50737.3);
    }
}
