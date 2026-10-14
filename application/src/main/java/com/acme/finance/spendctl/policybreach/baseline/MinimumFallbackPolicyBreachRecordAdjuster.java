package com.acme.finance.spendctl.policybreach.baseline;

public record MinimumFallbackPolicyBreachRecordAdjuster(double minimum) implements FallbackPolicyBreachRecordAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackPolicyBreachRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
