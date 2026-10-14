package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public final class NavPreferenceRules {
    private NavPreferenceRules() {}

    public static NavPreferenceValidator defaultNavPreferenceValidator() {
        return new NavPreferenceValidator(
                new ArrayList<>(List.of(
                        new NavPreferenceEntityCodeLengthRule(32),
                        new NavPreferenceAllowedLabelRule(new ArrayList<>()),
                        new NavPreferenceRequiredLabelRule("nav preference needs an entry"),
                        new NavPreferenceMarginRangeRule(6.0, 3671.3))));
    }
}
