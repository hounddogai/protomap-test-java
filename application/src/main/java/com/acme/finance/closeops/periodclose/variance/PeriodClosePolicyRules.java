package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public final class PeriodClosePolicyRules {
    private PeriodClosePolicyRules() {}

    public static PeriodClosePolicyValidator defaultPeriodClosePolicyValidator() {
        return new PeriodClosePolicyValidator(
                new ArrayList<>(List.of(
                        new PeriodClosePolicyActiveGuardRule(120),
                        new PeriodClosePolicyAllowedCodeRule(new ArrayList<>(List.of("adaptive"))),
                        new PeriodClosePolicyValueDateRangeRule(16, 64),
                        new PeriodClosePolicyRequiredCodeRule("period close policy needs a value"),
                        new PeriodClosePolicyRequiredLabelRule("period close policy needs this field"))));
    }
}
