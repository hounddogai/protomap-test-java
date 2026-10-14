package com.acme.finance.cashmgmt.pool.score;

import java.util.List;

public record TieredRegionalPoolLedgerAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalPoolLedgerStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalPoolLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
