package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class RollingPeriodCloseSnapshotRules {
    private RollingPeriodCloseSnapshotRules() {}

    public static RollingPeriodCloseSnapshotValidator defaultRollingPeriodCloseSnapshotValidator() {
        return new RollingPeriodCloseSnapshotValidator(
                new ArrayList<>(List.of(
                        new RollingPeriodCloseSnapshotPinnedGuardRule(80),
                        new RollingPeriodCloseSnapshotExposureRangeRule(8.2, 1979.7),
                        new RollingPeriodCloseSnapshotRequiredTitleRule("rolling period close snapshot needs a value"),
                        new RollingPeriodCloseSnapshotVersionRangeRule(16, 64),
                        new RollingPeriodCloseSnapshotCodePrefixRule("REF"),
                        new RollingPeriodCloseSnapshotAllowedCodeRule(new ArrayList<>(List.of("tiered"))))));
    }
}
