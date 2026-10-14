package com.acme.finance.closeops.reconciliation.budget;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationSummaryEngines {
    private ReconciliationSummaryEngines() {}

    public static ReconciliationSummaryEngine defaultReconciliationSummaryEngine() {
        return new ReconciliationSummaryEngine(
                new ArrayList<>(List.of(
                        new MinimumReconciliationSummaryAdjuster(47.7),
                        new ReconciliationSummaryGraceDaysOffsetAdjuster(0.01),
                        new TieredReconciliationSummaryAdjuster(
                                new ArrayList<>(List.of(951.0, 4891.0, 9468.0)),
                                new ArrayList<>(List.of(0.87, 1.15, 1.15))),
                        new NameReconciliationSummaryAdjuster(new HashMap<>(Map.of("east", 0.74, "north", 0.82))),
                        new RoundingReconciliationSummaryAdjuster(0.1))),
                new ArrayList<>(),
                1.5,
                63330.3);
    }
}
