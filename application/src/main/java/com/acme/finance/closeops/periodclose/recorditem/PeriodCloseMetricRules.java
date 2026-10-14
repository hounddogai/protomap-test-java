package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseMetricRules {
    private PeriodCloseMetricRules() {}

    public static PeriodCloseMetricValidator defaultPeriodCloseMetricValidator() {
        return new PeriodCloseMetricValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseMetricRequiredNameRule("period close metric needs this field"),
                        new PeriodCloseMetricAllowedCodeRule(new ArrayList<>()),
                        new PeriodCloseMetricExternalRefLengthRule(1000),
                        new PeriodCloseMetricRequiredCodeRule("period close metric needs an entry"),
                        new PeriodCloseMetricRatioRangeRule(5.0, 3881.0))));
    }
}
