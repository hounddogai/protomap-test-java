package com.acme.finance.spendctl.spendlimit.claim;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitClaimRules {
    private SpendLimitClaimRules() {}

    public static SpendLimitClaimValidator defaultSpendLimitClaimValidator() {
        return new SpendLimitClaimValidator(
                new ArrayList<>(List.of(
                        new SpendLimitClaimCostCenterLengthRule(32),
                        new SpendLimitClaimTitleLengthRule(16),
                        new SpendLimitClaimApprovedGuardRule(32),
                        new SpendLimitClaimRequiredTitleRule("spend limit claim needs this field"))));
    }
}
