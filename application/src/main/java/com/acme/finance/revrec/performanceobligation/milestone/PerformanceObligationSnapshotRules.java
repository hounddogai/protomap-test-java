package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationSnapshotRules {
    private PerformanceObligationSnapshotRules() {}

    public static PerformanceObligationSnapshotValidator defaultPerformanceObligationSnapshotValidator() {
        return new PerformanceObligationSnapshotValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationSnapshotRequiredEntityCodeRule("performance obligation snapshot needs a value"),
                        new PerformanceObligationSnapshotCodeLengthRule(255),
                        new PerformanceObligationSnapshotRequiredCodeRule("performance obligation snapshot needs an entry"),
                        new PerformanceObligationSnapshotFloorValueRangeRule(5.0, 2555.3),
                        new PerformanceObligationSnapshotUpdatedAtRangeRule(80, 255),
                        new PerformanceObligationSnapshotGraceDaysRangeRule(3600, 3600))));
    }
}
