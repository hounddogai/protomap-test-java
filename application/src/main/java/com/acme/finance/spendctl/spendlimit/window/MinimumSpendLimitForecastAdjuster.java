package com.acme.finance.spendctl.spendlimit.window;

public record MinimumSpendLimitForecastAdjuster(double minimum) implements SpendLimitForecastStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SpendLimitForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
