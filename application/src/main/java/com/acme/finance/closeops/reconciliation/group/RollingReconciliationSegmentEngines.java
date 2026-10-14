package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingReconciliationSegmentEngines {
    private RollingReconciliationSegmentEngines() {}

    public static RollingReconciliationSegmentEngine defaultRollingReconciliationSegmentEngine() {
        return new RollingReconciliationSegmentEngine(
                new ArrayList<>(List.of(
                        new RoundingRollingReconciliationSegmentAdjuster(0.05),
                        new NameRollingReconciliationSegmentAdjuster(
                                new HashMap<>(Map.of("east", 1.11, "west", 1.23, "online", 0.92))),
                        new CapRollingReconciliationSegmentAdjuster(4600.0),
                        new RollingReconciliationSegmentThresholdOffsetAdjuster(1.59),
                        new PercentRollingReconciliationSegmentAdjuster(13.3))),
                new ArrayList<>(),
                3.9,
                55938.7);
    }
}
