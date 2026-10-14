package com.acme.finance.spendctl.policybreach.manualbreachwindow;

public record MinimumLegacyPolicyBreachWindowAdjuster(double minimum) implements LegacyPolicyBreachWindowAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyPolicyBreachWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
