package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;

public record LimitBreachReviewFloorValueRangeRule(double min, double max) implements LimitBreachReviewRule {
    @Override
    public List<String> check(LimitBreachReview item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
