package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryFilingMetricRules {
    private PrimaryFilingMetricRules() {}

    public static PrimaryFilingMetricValidator defaultPrimaryFilingMetricValidator() {
        return new PrimaryFilingMetricValidator(
                new ArrayList<>(List.of(
                        new PrimaryFilingMetricScoreRangeRule(4.3, 4098.2),
                        new PrimaryFilingMetricGraceDaysRangeRule(120, 3600),
                        new PrimaryFilingMetricRequiredCodeRule("primary filing metric needs a value"),
                        new PrimaryFilingMetricCodePrefixRule("OPS"),
                        new PrimaryFilingMetricRequiredTitleRule("primary filing metric needs this field"),
                        new PrimaryFilingMetricCodeLengthRule(80))));
    }
}
