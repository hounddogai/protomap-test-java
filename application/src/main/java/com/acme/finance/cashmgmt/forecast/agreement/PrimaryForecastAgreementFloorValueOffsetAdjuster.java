package com.acme.finance.cashmgmt.forecast.agreement;

public record PrimaryForecastAgreementFloorValueOffsetAdjuster(double weight) implements PrimaryForecastAgreementStep {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(PrimaryForecastAgreement item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
