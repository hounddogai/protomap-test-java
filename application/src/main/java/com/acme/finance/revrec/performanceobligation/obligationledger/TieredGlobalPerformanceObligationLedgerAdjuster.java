package com.acme.finance.revrec.performanceobligation.obligationledger;

import java.util.List;

public record TieredGlobalPerformanceObligationLedgerAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalPerformanceObligationLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalPerformanceObligationLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
