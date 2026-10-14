package com.acme.finance.cashmgmt.cashposition.template;

public record MinimumCashPositionEntryAdjuster(double minimum) implements CashPositionEntryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
