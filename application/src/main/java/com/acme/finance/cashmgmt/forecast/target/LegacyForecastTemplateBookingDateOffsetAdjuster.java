package com.acme.finance.cashmgmt.forecast.target;

public record LegacyForecastTemplateBookingDateOffsetAdjuster(double weight) implements LegacyForecastTemplateFactor {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(LegacyForecastTemplate item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
