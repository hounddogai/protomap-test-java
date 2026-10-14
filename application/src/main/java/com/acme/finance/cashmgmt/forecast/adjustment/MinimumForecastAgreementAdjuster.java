package com.acme.finance.cashmgmt.forecast.adjustment;

public record MinimumForecastAgreementAdjuster(double minimum) implements ForecastAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
