package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public final class TieredAccrualClaimRules {
    private TieredAccrualClaimRules() {}

    public static TieredAccrualClaimValidator defaultTieredAccrualClaimValidator() {
        return new TieredAccrualClaimValidator(
                new ArrayList<>(List.of(
                        new TieredAccrualClaimMinimumRangeRule(9.1, 1566.0),
                        new TieredAccrualClaimActiveGuardRule(32),
                        new TieredAccrualClaimCodePrefixRule("ACM"),
                        new TieredAccrualClaimNameLengthRule(16))));
    }
}
