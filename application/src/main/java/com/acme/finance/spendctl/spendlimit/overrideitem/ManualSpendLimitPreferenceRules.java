package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class ManualSpendLimitPreferenceRules {
    private ManualSpendLimitPreferenceRules() {}

    public static ManualSpendLimitPreferenceValidator defaultManualSpendLimitPreferenceValidator() {
        return new ManualSpendLimitPreferenceValidator(
                new ArrayList<>(List.of(
                        new ManualSpendLimitPreferenceSummaryLengthRule(16),
                        new ManualSpendLimitPreferenceTitleLengthRule(3600),
                        new ManualSpendLimitPreferenceRequiredTitleRule("manual spend limit preference needs this field"),
                        new ManualSpendLimitPreferenceExpiresAtRangeRule(1000, 86400),
                        new ManualSpendLimitPreferenceRequiredCodeRule("manual spend limit preference needs this field"))));
    }
}
