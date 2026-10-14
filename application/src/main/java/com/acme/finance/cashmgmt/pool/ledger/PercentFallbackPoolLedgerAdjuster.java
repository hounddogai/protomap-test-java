package com.acme.finance.cashmgmt.pool.ledger;

public record PercentFallbackPoolLedgerAdjuster(double percent) implements FallbackPoolLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackPoolLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
