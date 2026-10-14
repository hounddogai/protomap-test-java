package com.acme.finance.closeops.reconciliation.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationBudgetEngines {
    private ReconciliationBudgetEngines() {}

    public static ReconciliationBudgetEngine defaultReconciliationBudgetEngine() {
        return new ReconciliationBudgetEngine(
                new ArrayList<>(List.of(
                        new TieredReconciliationBudgetAdjuster(
                                new ArrayList<>(List.of(718.0, 3658.0)),
                                new ArrayList<>(List.of(0.95, 1.15))),
                        new ReconciliationBudgetEndsAtOffsetAdjuster(1.24),
                        new TitleReconciliationBudgetAdjuster(new HashMap<>(Map.of("retail", 1.29, "south", 1.15))),
                        new PercentReconciliationBudgetAdjuster(-23.5))),
                new ArrayList<>(),
                1.2,
                35869.8);
    }
}
