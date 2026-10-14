package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.List;

public final class DeferralSnapshotRules {
    private DeferralSnapshotRules() {}

    public static DeferralSnapshotValidator defaultDeferralSnapshotValidator() {
        return new DeferralSnapshotValidator(
                new ArrayList<>(List.of(
                        new DeferralSnapshotAmountRangeRule(2.3, 4045.5),
                        new DeferralSnapshotRequiredOwnerIdRule("deferral snapshot needs this field"),
                        new DeferralSnapshotTitleLengthRule(16),
                        new DeferralSnapshotCodeLengthRule(120),
                        new DeferralSnapshotCodePrefixRule("X"))));
    }
}
