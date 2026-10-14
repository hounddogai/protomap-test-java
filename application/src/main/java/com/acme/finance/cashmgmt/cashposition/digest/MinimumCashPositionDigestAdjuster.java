package com.acme.finance.cashmgmt.cashposition.digest;

public record MinimumCashPositionDigestAdjuster(double minimum) implements CashPositionDigestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CashPositionDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
