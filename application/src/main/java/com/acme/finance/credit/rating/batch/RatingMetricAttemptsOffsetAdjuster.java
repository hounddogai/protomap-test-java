package com.acme.finance.credit.rating.batch;

public record RatingMetricAttemptsOffsetAdjuster(double weight) implements RatingMetricAdjuster {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(RatingMetric item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
