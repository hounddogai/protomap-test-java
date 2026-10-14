package com.acme.finance.cashmgmt.forecast.estimate;

public record MinimumDefaultForecastReviewAdjuster(double minimum) implements DefaultForecastReviewModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultForecastReview item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
