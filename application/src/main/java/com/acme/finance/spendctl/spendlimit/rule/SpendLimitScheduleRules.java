package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitScheduleRules {
    private SpendLimitScheduleRules() {}

    public static SpendLimitScheduleValidator defaultSpendLimitScheduleValidator() {
        return new SpendLimitScheduleValidator(
                new ArrayList<>(List.of(
                        new SpendLimitScheduleInterestRateRangeRule(4.6, 183.5),
                        new SpendLimitScheduleCodePrefixRule("ACM"),
                        new SpendLimitScheduleBudgetRangeRule(9.9, 2984.8),
                        new SpendLimitScheduleCodeLengthRule(80))));
    }
}
