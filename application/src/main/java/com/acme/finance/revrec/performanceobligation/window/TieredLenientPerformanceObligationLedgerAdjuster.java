package com.acme.finance.revrec.performanceobligation.window;

import java.util.List;

public record TieredLenientPerformanceObligationLedgerAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientPerformanceObligationLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientPerformanceObligationLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
