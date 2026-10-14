package com.acme.finance.credit.rating.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRatingRuleAdjuster(double step) implements RatingRuleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RatingRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
