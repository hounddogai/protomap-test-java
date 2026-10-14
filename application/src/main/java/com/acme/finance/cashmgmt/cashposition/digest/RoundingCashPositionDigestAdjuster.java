package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCashPositionDigestAdjuster(double step) implements CashPositionDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CashPositionDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
