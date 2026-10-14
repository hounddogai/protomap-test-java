package com.acme.finance.closeops.periodclose.closewindow;

import java.util.ArrayList;
import java.util.List;

public final class StrictPeriodCloseBatchRules {
    private StrictPeriodCloseBatchRules() {}

    public static StrictPeriodCloseBatchValidator defaultStrictPeriodCloseBatchValidator() {
        return new StrictPeriodCloseBatchValidator(
                new ArrayList<>(List.of(
                        new StrictPeriodCloseBatchRequiredCodeRule("strict period close batch needs a value"),
                        new StrictPeriodCloseBatchRequiredSourceRule("strict period close batch needs this field"),
                        new StrictPeriodCloseBatchRequiredNameRule("strict period close batch needs a value"),
                        new StrictPeriodCloseBatchNameLengthRule(16),
                        new StrictPeriodCloseBatchAllowedGlAccountRule(
                                new ArrayList<>(List.of("adaptive", "rolling", "primary"))),
                        new StrictPeriodCloseBatchGlAccountLengthRule(120))));
    }
}
