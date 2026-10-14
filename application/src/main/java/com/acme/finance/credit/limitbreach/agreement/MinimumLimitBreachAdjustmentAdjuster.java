package com.acme.finance.credit.limitbreach.agreement;

public record MinimumLimitBreachAdjustmentAdjuster(double minimum) implements LimitBreachAdjustmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LimitBreachAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
