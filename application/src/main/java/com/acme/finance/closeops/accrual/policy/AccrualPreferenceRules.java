package com.acme.finance.closeops.accrual.policy;

import java.util.ArrayList;
import java.util.List;

public final class AccrualPreferenceRules {
    private AccrualPreferenceRules() {}

    public static AccrualPreferenceValidator defaultAccrualPreferenceValidator() {
        return new AccrualPreferenceValidator(
                new ArrayList<>(List.of(
                        new AccrualPreferenceNameLengthRule(32),
                        new AccrualPreferenceAttemptsRangeRule(16, 120),
                        new AccrualPreferenceTitleLengthRule(80),
                        new AccrualPreferenceRequiredTitleRule("accrual preference needs this field"))));
    }
}
