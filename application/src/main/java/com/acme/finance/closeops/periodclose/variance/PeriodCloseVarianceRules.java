package com.acme.finance.closeops.periodclose.variance;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseVarianceRules {
    private PeriodCloseVarianceRules() {}

    public static PeriodCloseVarianceValidator defaultPeriodCloseVarianceValidator() {
        return new PeriodCloseVarianceValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseVarianceRequiredSegmentRule("period close variance needs an entry"),
                        new PeriodCloseVarianceAllowedCodeRule(new ArrayList<>()),
                        new PeriodCloseVarianceRequiredDescriptionRule("period close variance needs this field"),
                        new PeriodCloseVarianceCodePrefixRule("REF"),
                        new PeriodCloseVarianceCapacityRangeRule(1000, 3600))));
    }
}
