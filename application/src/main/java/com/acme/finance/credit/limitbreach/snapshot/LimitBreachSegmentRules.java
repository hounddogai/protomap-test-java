package com.acme.finance.credit.limitbreach.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachSegmentRules {
    private LimitBreachSegmentRules() {}

    public static LimitBreachSegmentValidator defaultLimitBreachSegmentValidator() {
        return new LimitBreachSegmentValidator(
                new ArrayList<>(List.of(
                        new LimitBreachSegmentRequiredNameRule("limit breach segment needs a value"),
                        new LimitBreachSegmentTenorDaysRangeRule(80, 3600),
                        new LimitBreachSegmentRequiredReviewerRule("limit breach segment needs a value"),
                        new LimitBreachSegmentBatchSizeRangeRule(120, 3600))));
    }
}
