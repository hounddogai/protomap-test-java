package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalPolicyBreachReviewRules {
    private SeasonalPolicyBreachReviewRules() {}

    public static SeasonalPolicyBreachReviewValidator defaultSeasonalPolicyBreachReviewValidator() {
        return new SeasonalPolicyBreachReviewValidator(
                new ArrayList<>(List.of(
                        new SeasonalPolicyBreachReviewRequiredTitleRule("seasonal policy breach review needs this field"),
                        new SeasonalPolicyBreachReviewTitleLengthRule(86400),
                        new SeasonalPolicyBreachReviewCodePrefixRule("OPS"))));
    }
}
