package com.acme.finance.cashmgmt.cashposition.positiondraft;

public record MinimumCashPositionMappingAdjuster(double minimum) implements CashPositionMappingAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
