package com.acme.finance.spendctl.policybreach.review;

import java.util.ArrayList;
import java.util.List;

public record SeasonalPolicyBreachReviewTitleLengthRule(int maxLength) implements SeasonalPolicyBreachReviewRule {
    @Override
    public List<String> check(SeasonalPolicyBreachReview item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
