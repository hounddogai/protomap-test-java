package com.acme.finance.leasing.amortization.group;

public record MinimumAmortizationGroupAdjuster(double minimum) implements AmortizationGroupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AmortizationGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
