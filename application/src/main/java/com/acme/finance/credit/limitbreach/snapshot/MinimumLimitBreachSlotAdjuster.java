package com.acme.finance.credit.limitbreach.snapshot;

public record MinimumLimitBreachSlotAdjuster(double minimum) implements LimitBreachSlotAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LimitBreachSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
