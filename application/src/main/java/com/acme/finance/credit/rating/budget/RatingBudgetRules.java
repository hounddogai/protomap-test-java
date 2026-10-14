package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.List;

public final class RatingBudgetRules {
    private RatingBudgetRules() {}

    public static RatingBudgetValidator defaultRatingBudgetValidator() {
        return new RatingBudgetValidator(
                new ArrayList<>(List.of(
                        new RatingBudgetFxRateRangeRule(1.6, 3655.7),
                        new RatingBudgetAllowedRegionRule(new ArrayList<>(List.of("adaptive", "weighted", "scheduled"))),
                        new RatingBudgetCodeLengthRule(255),
                        new RatingBudgetCodePrefixRule("OPS"))));
    }
}
