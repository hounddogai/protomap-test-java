package com.acme.finance.cashmgmt.cashposition.template;

public record CashPositionEntryAmountOffsetAdjuster(double weight) implements CashPositionEntryFactor {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(CashPositionEntry item, double value) {
        return value + item.getAmount() * weight;
    }
}
