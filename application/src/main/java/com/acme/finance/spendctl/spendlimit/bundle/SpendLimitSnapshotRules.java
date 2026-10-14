package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitSnapshotRules {
    private SpendLimitSnapshotRules() {}

    public static SpendLimitSnapshotValidator defaultSpendLimitSnapshotValidator() {
        return new SpendLimitSnapshotValidator(
                new ArrayList<>(List.of(
                        new SpendLimitSnapshotRevisionRangeRule(120, 1000),
                        new SpendLimitSnapshotExposureRangeRule(5.2, 4791.8),
                        new SpendLimitSnapshotLabelLengthRule(16),
                        new SpendLimitSnapshotAllowedCostCenterRule(new ArrayList<>(List.of("batched", "capped", "regional"))),
                        new SpendLimitSnapshotRequiredCodeRule("spend limit snapshot needs an entry"))));
    }
}
