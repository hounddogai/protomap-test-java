package com.acme.finance.cashmgmt.forecast.adjustment;

public record ForecastAgreementUpdatedAtOffsetAdjuster(double weight) implements ForecastAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(ForecastAgreement item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
