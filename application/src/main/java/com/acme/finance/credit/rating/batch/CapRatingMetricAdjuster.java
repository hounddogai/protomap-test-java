package com.acme.finance.credit.rating.batch;

public record CapRatingMetricAdjuster(double cap) implements RatingMetricAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RatingMetric item, double value) {
        return Math.min(value, cap);
    }
}
