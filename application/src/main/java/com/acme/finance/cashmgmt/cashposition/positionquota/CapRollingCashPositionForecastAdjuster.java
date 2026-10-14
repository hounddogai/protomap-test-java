package com.acme.finance.cashmgmt.cashposition.positionquota;

public record CapRollingCashPositionForecastAdjuster(double cap) implements RollingCashPositionForecastAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingCashPositionForecast item, double value) {
        return Math.min(value, cap);
    }
}
