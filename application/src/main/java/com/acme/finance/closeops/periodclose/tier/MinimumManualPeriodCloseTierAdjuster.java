package com.acme.finance.closeops.periodclose.tier;

public record MinimumManualPeriodCloseTierAdjuster(double minimum) implements ManualPeriodCloseTierModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualPeriodCloseTier item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
