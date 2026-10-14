package com.acme.finance.cashmgmt.cashposition.positiondraft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionMappingAdjuster(double step) implements CashPositionMappingAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
