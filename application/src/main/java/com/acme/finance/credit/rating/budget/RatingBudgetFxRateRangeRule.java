package com.acme.finance.credit.rating.budget;

import java.util.ArrayList;
import java.util.List;

public record RatingBudgetFxRateRangeRule(double min, double max) implements RatingBudgetRule {
    @Override
    public List<String> check(RatingBudget item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
