package com.acme.finance.credit.limitbreach.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class LimitBreachProfileRules {
    private LimitBreachProfileRules() {}

    public static LimitBreachProfileValidator defaultLimitBreachProfileValidator() {
        return new LimitBreachProfileValidator(
                new ArrayList<>(List.of(
                        new LimitBreachProfileCodePrefixRule("ACM"),
                        new LimitBreachProfileEndsAtRangeRule(16, 80),
                        new LimitBreachProfileAllowedReviewerRule(new ArrayList<>()),
                        new LimitBreachProfileNotesLengthRule(255),
                        new LimitBreachProfileTagsLimitRule(86400, new ArrayList<>(List.of("manual"))))));
    }
}
