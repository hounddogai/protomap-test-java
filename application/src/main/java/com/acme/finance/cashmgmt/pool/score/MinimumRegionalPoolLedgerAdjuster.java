package com.acme.finance.cashmgmt.pool.score;

public record MinimumRegionalPoolLedgerAdjuster(double minimum) implements RegionalPoolLedgerStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalPoolLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
