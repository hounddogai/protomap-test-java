package com.acme.finance.cashmgmt.pool.ledger;

import java.util.Map;

public record NameFallbackPoolLedgerAdjuster(Map<String, Double> factors) implements FallbackPoolLedgerAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(FallbackPoolLedger item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
