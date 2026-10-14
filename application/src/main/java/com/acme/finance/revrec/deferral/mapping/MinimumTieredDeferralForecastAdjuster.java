package com.acme.finance.revrec.deferral.mapping;

public record MinimumTieredDeferralForecastAdjuster(double minimum) implements TieredDeferralForecastStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredDeferralForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
