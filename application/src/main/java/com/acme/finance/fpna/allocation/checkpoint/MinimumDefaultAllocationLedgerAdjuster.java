package com.acme.finance.fpna.allocation.checkpoint;

public record MinimumDefaultAllocationLedgerAdjuster(double minimum) implements DefaultAllocationLedgerStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultAllocationLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
