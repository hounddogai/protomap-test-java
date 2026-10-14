package com.acme.finance.credit.limitbreach.breachgroup;

public record MinimumLimitBreachOverrideAdjuster(double minimum) implements LimitBreachOverrideFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LimitBreachOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
