package com.acme.finance.cashmgmt.pool.ledger;

import java.util.List;

public record TieredFallbackPoolLedgerAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackPoolLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackPoolLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
