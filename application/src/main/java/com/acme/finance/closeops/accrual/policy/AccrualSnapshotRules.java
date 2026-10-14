package com.acme.finance.closeops.accrual.policy;

import java.util.ArrayList;
import java.util.List;

public final class AccrualSnapshotRules {
    private AccrualSnapshotRules() {}

    public static AccrualSnapshotValidator defaultAccrualSnapshotValidator() {
        return new AccrualSnapshotValidator(
                new ArrayList<>(List.of(
                        new AccrualSnapshotLabelLengthRule(32),
                        new AccrualSnapshotSequenceRangeRule(255, 3600),
                        new AccrualSnapshotUpdatedAtRangeRule(16, 16))));
    }
}
