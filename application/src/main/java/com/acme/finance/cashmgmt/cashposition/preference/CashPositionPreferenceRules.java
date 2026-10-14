package com.acme.finance.cashmgmt.cashposition.preference;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionPreferenceRules {
    private CashPositionPreferenceRules() {}

    public static CashPositionPreferenceValidator defaultCashPositionPreferenceValidator() {
        return new CashPositionPreferenceValidator(
                new ArrayList<>(List.of(
                        new CashPositionPreferenceCodePrefixRule("X"),
                        new CashPositionPreferenceThresholdRangeRule(0.6, 3913.2),
                        new CashPositionPreferenceTenorDaysRangeRule(1000, 3600),
                        new CashPositionPreferenceRequiredUnitRule("cash position preference needs a value"))));
    }
}
