package com.acme.finance.revrec.deferral.baseline;

public record MinimumRollingDeferralForecastAdjuster(double minimum) implements RollingDeferralForecastStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingDeferralForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
