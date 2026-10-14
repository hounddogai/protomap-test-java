package com.acme.finance.leasing.amortization.cycle;

public record MinimumAmortizationCycleAdjuster(double minimum) implements AmortizationCycleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AmortizationCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
