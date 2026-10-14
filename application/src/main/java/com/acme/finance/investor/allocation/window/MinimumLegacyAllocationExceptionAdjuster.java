package com.acme.finance.investor.allocation.window;

public record MinimumLegacyAllocationExceptionAdjuster(double minimum) implements LegacyAllocationExceptionStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyAllocationException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
