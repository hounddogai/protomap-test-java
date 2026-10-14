package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import java.util.ArrayList;
import java.util.List;

public final class LegacyPolicyBreachWindowRules {
    private LegacyPolicyBreachWindowRules() {}

    public static LegacyPolicyBreachWindowValidator defaultLegacyPolicyBreachWindowValidator() {
        return new LegacyPolicyBreachWindowValidator(
                new ArrayList<>(List.of(
                        new LegacyPolicyBreachWindowNameLengthRule(80),
                        new LegacyPolicyBreachWindowFiscalPeriodLengthRule(255),
                        new LegacyPolicyBreachWindowAllowedNameRule(new ArrayList<>(List.of("lenient", "tiered"))),
                        new LegacyPolicyBreachWindowRequiredCodeRule("legacy policy breach window needs a value"),
                        new LegacyPolicyBreachWindowRequiredFiscalPeriodRule("legacy policy breach window needs a value"),
                        new LegacyPolicyBreachWindowRequiredLabelRule("legacy policy breach window needs an entry"))));
    }
}
