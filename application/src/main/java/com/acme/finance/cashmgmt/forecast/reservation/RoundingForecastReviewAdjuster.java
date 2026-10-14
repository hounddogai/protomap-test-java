package com.acme.finance.cashmgmt.forecast.reservation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastReviewAdjuster(double step) implements ForecastReviewModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastReview item, double value) {
        return Numbers.roundTo(value, step);
    }
}
