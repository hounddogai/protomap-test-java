package com.acme.finance.cashmgmt.pool.ledger;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackPoolLedgerAdjuster(double step) implements FallbackPoolLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackPoolLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
