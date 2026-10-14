package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachReviewLimitRangeRule(int min, int max) implements PolicyBreachReviewRule {
    @Override
    public List<String> check(PolicyBreachReview item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
