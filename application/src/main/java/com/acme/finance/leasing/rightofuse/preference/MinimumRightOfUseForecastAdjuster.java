package com.acme.finance.leasing.rightofuse.preference;

public record MinimumRightOfUseForecastAdjuster(double minimum) implements RightOfUseForecastStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RightOfUseForecast item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
