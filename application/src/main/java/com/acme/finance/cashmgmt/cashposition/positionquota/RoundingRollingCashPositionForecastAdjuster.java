package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingCashPositionForecastAdjuster(double step) implements RollingCashPositionForecastAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingCashPositionForecast item, double value) {
        return Numbers.roundTo(value, step);
    }
}
