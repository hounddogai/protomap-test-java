package com.acme.finance.closeops.periodclose.rollup;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseTemplateRules {
    private PeriodCloseTemplateRules() {}

    public static PeriodCloseTemplateValidator defaultPeriodCloseTemplateValidator() {
        return new PeriodCloseTemplateValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseTemplateRequiredCodeRule("period close template needs this field"),
                        new PeriodCloseTemplateRequiredNameRule("period close template needs an entry"),
                        new PeriodCloseTemplateCreatedAtRangeRule(16, 80),
                        new PeriodCloseTemplateAllowedNameRule(new ArrayList<>(List.of("batched"))),
                        new PeriodCloseTemplateVisibleGuardRule(80))));
    }
}
