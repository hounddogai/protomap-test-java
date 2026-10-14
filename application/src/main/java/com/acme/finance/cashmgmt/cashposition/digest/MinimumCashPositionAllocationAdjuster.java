package com.acme.finance.cashmgmt.cashposition.digest;

public record MinimumCashPositionAllocationAdjuster(double minimum) implements CashPositionAllocationFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
