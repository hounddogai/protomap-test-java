package com.acme.finance.cashmgmt.cashposition.digest;

public record MinimumCashPositionSlotAdjuster(double minimum) implements CashPositionSlotFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
