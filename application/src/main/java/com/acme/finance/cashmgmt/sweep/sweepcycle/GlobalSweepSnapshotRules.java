package com.acme.finance.cashmgmt.sweep.sweepcycle;

import java.util.ArrayList;
import java.util.List;

public final class GlobalSweepSnapshotRules {
    private GlobalSweepSnapshotRules() {}

    public static GlobalSweepSnapshotValidator defaultGlobalSweepSnapshotValidator() {
        return new GlobalSweepSnapshotValidator(
                new ArrayList<>(List.of(
                        new GlobalSweepSnapshotAllowedCurrencyRule(new ArrayList<>(List.of("default", "manual", "batched"))),
                        new GlobalSweepSnapshotSegmentLengthRule(3600),
                        new GlobalSweepSnapshotCreatedAtRangeRule(80, 1000),
                        new GlobalSweepSnapshotCapacityRangeRule(64, 120),
                        new GlobalSweepSnapshotRequiredCategoryRule("global sweep snapshot needs a value"))));
    }
}
