package com.acme.finance.closeops.reconciliation.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ScheduledReconciliationRequestEngines {
    private ScheduledReconciliationRequestEngines() {}

    public static ScheduledReconciliationRequestEngine defaultScheduledReconciliationRequestEngine() {
        return new ScheduledReconciliationRequestEngine(
                new ArrayList<>(List.of(
                        new TieredScheduledReconciliationRequestAdjuster(
                                new ArrayList<>(List.of(3545.0, 4686.0, 5273.0, 6701.0)),
                                new ArrayList<>(List.of(0.88, 0.87, 0.99, 0.91))),
                        new TitleScheduledReconciliationRequestAdjuster(new HashMap<>(Map.of("south", 1.02, "online", 0.95))),
                        new CapScheduledReconciliationRequestAdjuster(41268.0),
                        new ScheduledReconciliationRequestCreatedAtOffsetAdjuster(1.96),
                        new MinimumScheduledReconciliationRequestAdjuster(37.8))),
                new ArrayList<>(),
                2.4,
                62993.9);
    }
}
