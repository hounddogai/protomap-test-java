package com.acme.finance.revrec.deferral.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingDeferralForecastAdjuster(double step) implements RollingDeferralForecastStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingDeferralForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
