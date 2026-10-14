package com.acme.finance.credit.limitbreach.metric;

public record MinimumManualLimitBreachGroupAdjuster(double minimum) implements ManualLimitBreachGroupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualLimitBreachGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
