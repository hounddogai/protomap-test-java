package com.acme.finance.credit.limitbreach.metric;

public record MinimumLimitBreachEntryAdjuster(double minimum) implements LimitBreachEntryAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LimitBreachEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
