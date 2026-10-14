package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public record CappedRatingPlanQuantityRangeRule(int min, int max) implements CappedRatingPlanRule {
    @Override
    public List<String> check(CappedRatingPlan item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
