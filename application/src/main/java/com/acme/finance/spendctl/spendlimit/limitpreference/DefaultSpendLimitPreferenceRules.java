package com.acme.finance.spendctl.spendlimit.limitpreference;

import java.util.ArrayList;
import java.util.List;

public final class DefaultSpendLimitPreferenceRules {
    private DefaultSpendLimitPreferenceRules() {}

    public static DefaultSpendLimitPreferenceValidator defaultDefaultSpendLimitPreferenceValidator() {
        return new DefaultSpendLimitPreferenceValidator(
                new ArrayList<>(List.of(
                        new DefaultSpendLimitPreferenceRequiredTitleRule("default spend limit preference needs this field"),
                        new DefaultSpendLimitPreferenceTitleLengthRule(86400),
                        new DefaultSpendLimitPreferenceCodePrefixRule("ACM"),
                        new DefaultSpendLimitPreferenceCodeLengthRule(32),
                        new DefaultSpendLimitPreferenceBatchSizeRangeRule(32, 80))));
    }
}
