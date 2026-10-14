package com.acme.finance.cashmgmt.forecast.estimate;

public record PercentDefaultForecastReviewAdjuster(double percent) implements DefaultForecastReviewModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultForecastReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
