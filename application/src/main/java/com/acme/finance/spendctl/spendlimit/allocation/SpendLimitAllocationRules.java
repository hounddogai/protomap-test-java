package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitAllocationRules {
    private SpendLimitAllocationRules() {}

    public static SpendLimitAllocationValidator defaultSpendLimitAllocationValidator() {
        return new SpendLimitAllocationValidator(
                new ArrayList<>(List.of(
                        new SpendLimitAllocationPinnedGuardRule(86400),
                        new SpendLimitAllocationPriorityRangeRule(64, 3600),
                        new SpendLimitAllocationCodePrefixRule("X"),
                        new SpendLimitAllocationRequiredCodeRule("spend limit allocation needs an entry"),
                        new SpendLimitAllocationCodeLengthRule(32),
                        new SpendLimitAllocationRequiredNameRule("spend limit allocation needs an entry"))));
    }
}
