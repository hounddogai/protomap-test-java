package com.acme.finance.closeops.accrual.preference;

import java.util.ArrayList;
import java.util.List;

public final class LegacyAccrualPreferenceRules {
    private LegacyAccrualPreferenceRules() {}

    public static LegacyAccrualPreferenceValidator defaultLegacyAccrualPreferenceValidator() {
        return new LegacyAccrualPreferenceValidator(
                new ArrayList<>(List.of(
                        new LegacyAccrualPreferenceRequiredLabelRule("legacy accrual preference needs a value"),
                        new LegacyAccrualPreferenceAttemptsRangeRule(16, 32),
                        new LegacyAccrualPreferenceCodePrefixRule("Q"))));
    }
}
