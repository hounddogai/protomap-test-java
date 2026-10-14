package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;

public final class TieredDeferralSnapshotRules {
    private TieredDeferralSnapshotRules() {}

    public static TieredDeferralSnapshotValidator defaultTieredDeferralSnapshotValidator() {
        return new TieredDeferralSnapshotValidator(
                new ArrayList<>(List.of(
                        new TieredDeferralSnapshotStartsAtRangeRule(16, 80),
                        new TieredDeferralSnapshotPinnedGuardRule(6.2),
                        new TieredDeferralSnapshotMinimumRangeRule(9.1, 2940.2),
                        new TieredDeferralSnapshotRequiredEntityCodeRule("tiered deferral snapshot needs a value"),
                        new TieredDeferralSnapshotEntityCodeLengthRule(16),
                        new TieredDeferralSnapshotCodePrefixRule("ACM"))));
    }
}
