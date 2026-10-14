package com.acme.finance.cashmgmt.pool.ledger;

public record CapFallbackPoolLedgerAdjuster(double cap) implements FallbackPoolLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackPoolLedger item, double value) {
        return Math.min(value, cap);
    }
}
