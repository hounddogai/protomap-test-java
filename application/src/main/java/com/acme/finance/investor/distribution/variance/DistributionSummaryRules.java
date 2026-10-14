package com.acme.finance.investor.distribution.variance;

import java.util.ArrayList;
import java.util.List;

public final class DistributionSummaryRules {
    private DistributionSummaryRules() {}

    public static DistributionSummaryValidator defaultDistributionSummaryValidator() {
        return new DistributionSummaryValidator(
                new ArrayList<>(List.of(
                        new DistributionSummaryCodePrefixRule("OPS"),
                        new DistributionSummaryDurationMinutesRangeRule(86400, 86400),
                        new DistributionSummaryRequiredNameRule("distribution summary needs a value"),
                        new DistributionSummaryRequiredSegmentRule("distribution summary needs this field"),
                        new DistributionSummaryRequiredTimezoneRule("distribution summary needs a value"))));
    }
}
