package com.acme.finance.leasing.amortization.amortizationcycle;

public record MinimumDefaultAmortizationCycleAdjuster(double minimum) implements DefaultAmortizationCycleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultAmortizationCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
