package com.acme.finance.credit.rating.budget;

public record PercentRatingBudgetAdjuster(double percent) implements RatingBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
