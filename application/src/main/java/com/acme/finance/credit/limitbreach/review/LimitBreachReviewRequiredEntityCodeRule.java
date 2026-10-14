package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachReviewRequiredEntityCodeRule(String message) implements LimitBreachReviewRule {
    @Override
    public List<String> check(LimitBreachReview item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
