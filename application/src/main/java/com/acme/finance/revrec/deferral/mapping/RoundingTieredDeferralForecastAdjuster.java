package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredDeferralForecastAdjuster(double step) implements TieredDeferralForecastStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredDeferralForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
