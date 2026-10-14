package com.acme.finance.revrec.deferral.baseline;

public record RollingDeferralForecastWindowDaysOffsetAdjuster(double weight) implements RollingDeferralForecastStep {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(RollingDeferralForecast item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
