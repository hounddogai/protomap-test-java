package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAccrualSnapshotRules {
    private LegacyAccrualSnapshotRules() {}

    public static LegacyAccrualSnapshotValidator defaultLegacyAccrualSnapshotValidator() {
        return new LegacyAccrualSnapshotValidator(
                new ArrayList<>(List.of(
                        new LegacyAccrualSnapshotReviewerLengthRule(255),
                        new LegacyAccrualSnapshotFxRateRangeRule(3.9, 2536.1),
                        new LegacyAccrualSnapshotCodeLengthRule(80),
                        new LegacyAccrualSnapshotAllowedLabelRule(new ArrayList<>(List.of("primary", "pending"))))));
    }
}
