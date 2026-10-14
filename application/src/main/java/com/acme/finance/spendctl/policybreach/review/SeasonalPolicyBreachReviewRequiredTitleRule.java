package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPolicyBreachReviewRequiredTitleRule(String message) implements SeasonalPolicyBreachReviewRule {
    @Override
    public List<String> check(SeasonalPolicyBreachReview item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
