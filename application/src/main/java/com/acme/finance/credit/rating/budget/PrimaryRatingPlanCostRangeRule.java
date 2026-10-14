package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRatingPlanCostRangeRule(double min, double max) implements PrimaryRatingPlanRule {
    @Override
    public List<String> check(PrimaryRatingPlan item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
