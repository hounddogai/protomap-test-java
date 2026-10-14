package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.List;

public record PolicyBreachReviewRequiredCodeRule(String message) implements PolicyBreachReviewRule {
    @Override
    public List<String> check(PolicyBreachReview item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
