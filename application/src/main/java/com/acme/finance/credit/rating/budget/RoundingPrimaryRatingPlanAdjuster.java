package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryRatingPlanAdjuster(double step) implements PrimaryRatingPlanAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryRatingPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
