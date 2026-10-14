package com.acme.finance.cashmgmt.forecast.adjustment;

public record CapForecastAgreementAdjuster(double cap) implements ForecastAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ForecastAgreement item, double value) {
        return Math.min(value, cap);
    }
}
