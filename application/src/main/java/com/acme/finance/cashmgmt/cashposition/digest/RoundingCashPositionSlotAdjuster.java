package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionSlotAdjuster(double step) implements CashPositionSlotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
