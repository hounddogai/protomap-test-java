package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionRecordAdjuster(double step) implements CashPositionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
