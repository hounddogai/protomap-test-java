package com.acme.finance.credit.rating.batch;

public record MinimumRatingMetricAdjuster(double minimum) implements RatingMetricAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RatingMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
