package com.acme.finance.closeops.accrual.window;

public record MinimumAccrualAllocationAdjuster(double minimum) implements AccrualAllocationModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
