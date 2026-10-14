package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

public record MinimumAdaptivePolicyBreachWindowAdjuster(double minimum) implements AdaptivePolicyBreachWindowStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptivePolicyBreachWindow item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
