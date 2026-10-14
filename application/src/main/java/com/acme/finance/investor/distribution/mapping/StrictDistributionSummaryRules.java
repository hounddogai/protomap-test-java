package com.acme.finance.investor.distribution.mapping;

import java.util.ArrayList;
import java.util.List;

public final class StrictDistributionSummaryRules {
    private StrictDistributionSummaryRules() {}

    public static StrictDistributionSummaryValidator defaultStrictDistributionSummaryValidator() {
        return new StrictDistributionSummaryValidator(
                new ArrayList<>(List.of(
                        new StrictDistributionSummaryRequiredSourceRule("strict distribution summary needs a value"),
                        new StrictDistributionSummaryGraceDaysRangeRule(16, 3600),
                        new StrictDistributionSummaryCodePrefixRule("OPS"),
                        new StrictDistributionSummarySourceLengthRule(64),
                        new StrictDistributionSummarySegmentLengthRule(255),
                        new StrictDistributionSummaryAllowedCodeRule(new ArrayList<>(List.of("regional", "global", "fallback"))))));
    }
}
