package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public final class PolicyBreachReviewRules {
    private PolicyBreachReviewRules() {}

    public static PolicyBreachReviewValidator defaultPolicyBreachReviewValidator() {
        return new PolicyBreachReviewValidator(
                new ArrayList<>(List.of(
                        new PolicyBreachReviewRequiredCategoryRule("policy breach review needs this field"),
                        new PolicyBreachReviewAllowedLabelRule(new ArrayList<>(List.of("manual", "seasonal"))),
                        new PolicyBreachReviewLimitRangeRule(64, 80),
                        new PolicyBreachReviewCategoryLengthRule(80),
                        new PolicyBreachReviewRequiredCodeRule("policy breach review needs a value"))));
    }
}
