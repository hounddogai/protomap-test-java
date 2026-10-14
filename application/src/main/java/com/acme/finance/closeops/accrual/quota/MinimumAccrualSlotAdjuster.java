package com.acme.finance.closeops.accrual.quota;

public record MinimumAccrualSlotAdjuster(double minimum) implements AccrualSlotAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
