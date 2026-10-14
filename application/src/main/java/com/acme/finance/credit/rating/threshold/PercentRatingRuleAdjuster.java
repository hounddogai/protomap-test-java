package com.acme.finance.credit.rating.threshold;

public record PercentRatingRuleAdjuster(double percent) implements RatingRuleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RatingRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
