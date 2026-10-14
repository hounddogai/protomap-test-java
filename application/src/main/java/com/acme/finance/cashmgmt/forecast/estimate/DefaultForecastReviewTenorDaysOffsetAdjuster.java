package com.acme.finance.cashmgmt.forecast.estimate;

public record DefaultForecastReviewTenorDaysOffsetAdjuster(double weight) implements DefaultForecastReviewModifier {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(DefaultForecastReview item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
