package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachReviewRules {
    private LimitBreachReviewRules() {}

    public static LimitBreachReviewValidator defaultLimitBreachReviewValidator() {
        return new LimitBreachReviewValidator(
                new ArrayList<>(List.of(
                        new LimitBreachReviewRequiredEntityCodeRule("limit breach review needs a value"),
                        new LimitBreachReviewFloorValueRangeRule(3.6, 4895.1),
                        new LimitBreachReviewCodePrefixRule("REF"),
                        new LimitBreachReviewChannelLengthRule(86400))));
    }
}
