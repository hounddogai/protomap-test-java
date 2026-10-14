package com.acme.finance.cashmgmt.cashposition.digest;

public record CashPositionSlotAmountOffsetAdjuster(double weight) implements CashPositionSlotFactor {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(CashPositionSlot item, double value) {
        return value + item.getAmount() * weight;
    }
}
