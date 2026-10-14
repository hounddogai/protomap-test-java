package com.acme.finance.cashmgmt.cashposition.positionquota;

public record PercentRollingCashPositionForecastAdjuster(
        double percent) implements RollingCashPositionForecastAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingCashPositionForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
