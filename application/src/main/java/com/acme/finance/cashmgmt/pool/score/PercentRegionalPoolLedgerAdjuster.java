package com.acme.finance.cashmgmt.pool.score;

public record PercentRegionalPoolLedgerAdjuster(double percent) implements RegionalPoolLedgerStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalPoolLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
