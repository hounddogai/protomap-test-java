package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseMappingRules {
    private PeriodCloseMappingRules() {}

    public static PeriodCloseMappingValidator defaultPeriodCloseMappingValidator() {
        return new PeriodCloseMappingValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseMappingBudgetRangeRule(5.5, 4756.8),
                        new PeriodCloseMappingMarginRangeRule(6.8, 4140.5),
                        new PeriodCloseMappingCodePrefixRule("OPS"),
                        new PeriodCloseMappingRequiredNameRule("period close mapping needs this field"))));
    }
}
