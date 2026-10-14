package com.acme.finance.credit.rating.budget;

public record CapRatingBudgetAdjuster(double cap) implements RatingBudgetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingBudget item, double value) {
        return Math.min(value, cap);
    }
}
