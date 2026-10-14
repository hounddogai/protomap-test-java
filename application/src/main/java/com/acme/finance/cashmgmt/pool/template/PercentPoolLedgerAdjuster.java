package com.acme.finance.cashmgmt.pool.template;

public record PercentPoolLedgerAdjuster(double percent) implements PoolLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PoolLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
