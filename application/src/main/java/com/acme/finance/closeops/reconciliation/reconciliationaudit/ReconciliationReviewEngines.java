package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public final class ReconciliationReviewEngines {
    private ReconciliationReviewEngines() {}

    public static ReconciliationReviewEngine defaultReconciliationReviewEngine() {
        return new ReconciliationReviewEngine(
                new ArrayList<>(List.of(
                        new RoundingReconciliationReviewAdjuster(0.1),
                        new TieredReconciliationReviewAdjuster(
                                new ArrayList<>(List.of(6314.0, 7478.0, 8339.0)),
                                new ArrayList<>(List.of(1.0, 1.15, 1.04))),
                        new PercentReconciliationReviewAdjuster(5.3))),
                new ArrayList<>(),
                1.2,
                37515.1);
    }
}
