package com.acme.finance.closeops.periodclose.estimate;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseBundleRules {
    private PeriodCloseBundleRules() {}

    public static PeriodCloseBundleValidator defaultPeriodCloseBundleValidator() {
        return new PeriodCloseBundleValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseBundleRequiredLabelRule("period close bundle needs an entry"),
                        new PeriodCloseBundleRequiredCodeRule("period close bundle needs a value"),
                        new PeriodCloseBundleExternalRefLengthRule(16),
                        new PeriodCloseBundleLabelLengthRule(120),
                        new PeriodCloseBundleRequiredRegionRule("period close bundle needs a value"))));
    }
}
