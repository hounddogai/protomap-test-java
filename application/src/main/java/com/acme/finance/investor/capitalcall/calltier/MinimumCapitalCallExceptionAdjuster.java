package com.acme.finance.investor.capitalcall.calltier;

public record MinimumCapitalCallExceptionAdjuster(double minimum) implements CapitalCallExceptionStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CapitalCallException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
