package com.acme.finance.cashmgmt.forecast.reservation;

public record ForecastReviewCreatedAtOffsetAdjuster(double weight) implements ForecastReviewModifier {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(ForecastReview item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
