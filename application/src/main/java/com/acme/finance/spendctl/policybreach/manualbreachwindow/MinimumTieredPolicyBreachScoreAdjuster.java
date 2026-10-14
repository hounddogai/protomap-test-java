package com.acme.finance.spendctl.policybreach.manualbreachwindow;

public record MinimumTieredPolicyBreachScoreAdjuster(double minimum) implements TieredPolicyBreachScoreAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredPolicyBreachScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
