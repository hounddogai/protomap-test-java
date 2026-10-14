package com.acme.finance.fpna.allocation.notice;

public record MinimumAllocationLedgerAdjuster(double minimum) implements AllocationLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
