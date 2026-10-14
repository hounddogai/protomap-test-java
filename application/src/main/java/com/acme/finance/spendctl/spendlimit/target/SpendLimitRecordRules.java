package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitRecordRules {
    private SpendLimitRecordRules() {}

    public static SpendLimitRecordValidator defaultSpendLimitRecordValidator() {
        return new SpendLimitRecordValidator(
                new ArrayList<>(List.of(
                        new SpendLimitRecordRequiredTitleRule("spend limit record needs an entry"),
                        new SpendLimitRecordRequiredCodeRule("spend limit record needs an entry"),
                        new SpendLimitRecordAmountRangeRule(1.2, 1337.5),
                        new SpendLimitRecordCodePrefixRule("X"),
                        new SpendLimitRecordAllowedTitleRule(new ArrayList<>(List.of("fallback", "fallback", "scheduled"))),
                        new SpendLimitRecordActiveGuardRule(9.5))));
    }
}
