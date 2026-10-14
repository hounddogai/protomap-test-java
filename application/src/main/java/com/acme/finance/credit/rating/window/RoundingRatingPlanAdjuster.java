package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRatingPlanAdjuster(double step) implements RatingPlanAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RatingPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
