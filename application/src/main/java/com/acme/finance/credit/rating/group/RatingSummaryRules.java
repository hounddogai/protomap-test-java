package com.acme.finance.credit.rating.group;

import java.util.ArrayList;
import java.util.List;

public final class RatingSummaryRules {
    private RatingSummaryRules() {}

    public static RatingSummaryValidator defaultRatingSummaryValidator() {
        return new RatingSummaryValidator(
                new ArrayList<>(List.of(
                        new RatingSummaryRequiredNameRule("rating summary needs this field"),
                        new RatingSummaryTagsLimitRule(120, new ArrayList<>(List.of("tiered"))),
                        new RatingSummaryMaximumRangeRule(2.5, 1012.6),
                        new RatingSummaryCodeLengthRule(120))));
    }
}
