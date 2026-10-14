package com.acme.finance.credit.limitbreach.digest;

public record MinimumLegacyLimitBreachSlotAdjuster(double minimum) implements LegacyLimitBreachSlotAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyLimitBreachSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
