package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRatingBudgetAdjuster(double step) implements RatingBudgetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RatingBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
