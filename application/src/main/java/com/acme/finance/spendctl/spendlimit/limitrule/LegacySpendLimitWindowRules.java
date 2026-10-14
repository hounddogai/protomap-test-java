package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.ArrayList;
import java.util.List;

public final class LegacySpendLimitWindowRules {
    private LegacySpendLimitWindowRules() {}

    public static LegacySpendLimitWindowValidator defaultLegacySpendLimitWindowValidator() {
        return new LegacySpendLimitWindowValidator(
                new ArrayList<>(List.of(
                        new LegacySpendLimitWindowMaximumRangeRule(3.3, 1847.0),
                        new LegacySpendLimitWindowRequiredNameRule("legacy spend limit window needs this field"),
                        new LegacySpendLimitWindowUpdatedAtRangeRule(32, 64),
                        new LegacySpendLimitWindowCurrencyLengthRule(1000),
                        new LegacySpendLimitWindowExpiresAtRangeRule(16, 255))));
    }
}
