package com.acme.finance.revrec.deferral.estimate;

public record DeferralForecastQuantityOffsetAdjuster(double weight) implements DeferralForecastAdjuster {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(DeferralForecast item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
