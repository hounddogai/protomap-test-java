package com.acme.finance.cashmgmt.forecast.estimate;

public record CapDefaultForecastReviewAdjuster(double cap) implements DefaultForecastReviewModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultForecastReview item, double value) {
        return Math.min(value, cap);
    }
}
