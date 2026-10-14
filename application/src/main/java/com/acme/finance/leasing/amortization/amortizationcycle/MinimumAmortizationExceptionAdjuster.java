package com.acme.finance.leasing.amortization.amortizationcycle;

public record MinimumAmortizationExceptionAdjuster(double minimum) implements AmortizationExceptionFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AmortizationException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
