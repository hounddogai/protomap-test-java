package com.acme.finance.spendctl.spendlimit.preference;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitPreferenceRules {
    private SpendLimitPreferenceRules() {}

    public static SpendLimitPreferenceValidator defaultSpendLimitPreferenceValidator() {
        return new SpendLimitPreferenceValidator(
                new ArrayList<>(List.of(
                        new SpendLimitPreferenceTenorDaysRangeRule(120, 1000),
                        new SpendLimitPreferenceRequiredOwnerIdRule("spend limit preference needs this field"),
                        new SpendLimitPreferenceAllowedCurrencyRule(new ArrayList<>(List.of("tiered", "regional", "strict"))),
                        new SpendLimitPreferenceOwnerIdLengthRule(64))));
    }
}
