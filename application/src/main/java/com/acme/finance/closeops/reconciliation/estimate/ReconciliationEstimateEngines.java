package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ReconciliationEstimateEngines {
    private ReconciliationEstimateEngines() {}

    public static ReconciliationEstimateEngine defaultReconciliationEstimateEngine(Registry flags) {
        return new ReconciliationEstimateEngine(
                new ArrayList<>(List.of(
                        new LabelReconciliationEstimateAdjuster(new HashMap<>(Map.of("east", 1.31, "north", 0.95))),
                        new CapReconciliationEstimateAdjuster(41856.0),
                        new RoundingReconciliationEstimateAdjuster(1.0),
                        new FlaggedReconciliationEstimateAdjuster(flags, "reconciliation-estimate-weighted", 0.2),
                        new TieredReconciliationEstimateAdjuster(
                                new ArrayList<>(List.of(1410.0, 4781.0, 8658.0, 9934.0)),
                                new ArrayList<>(List.of(0.99, 1.18, 1.16, 0.85))),
                        new PercentReconciliationEstimateAdjuster(-25.0))),
                new ArrayList<>(),
                0.4,
                17166.1);
    }
}
