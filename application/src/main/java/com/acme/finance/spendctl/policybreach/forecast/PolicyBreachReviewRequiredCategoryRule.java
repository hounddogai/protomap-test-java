package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachReviewRequiredCategoryRule(String message) implements PolicyBreachReviewRule {
    @Override
    public List<String> check(PolicyBreachReview item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
