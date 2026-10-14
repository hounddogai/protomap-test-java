package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitWindowRules {
    private SpendLimitWindowRules() {}

    public static SpendLimitWindowValidator defaultSpendLimitWindowValidator() {
        return new SpendLimitWindowValidator(
                new ArrayList<>(List.of(
                        new SpendLimitWindowCodeLengthRule(255),
                        new SpendLimitWindowRequiredCodeRule("spend limit window needs an entry"),
                        new SpendLimitWindowSegmentLengthRule(86400),
                        new SpendLimitWindowSourceLengthRule(16),
                        new SpendLimitWindowCodePrefixRule("ACM"))));
    }
}
