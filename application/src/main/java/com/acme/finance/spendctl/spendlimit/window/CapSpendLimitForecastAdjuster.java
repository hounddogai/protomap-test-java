package com.acme.finance.spendctl.spendlimit.window;

public record CapSpendLimitForecastAdjuster(double cap) implements SpendLimitForecastStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SpendLimitForecast item, double value) {
        return Math.min(value, cap);
    }
}
