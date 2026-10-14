package com.acme.finance.closeops.periodclose.budget;

import java.util.List;

public record TieredPeriodCloseLedgerAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PeriodCloseLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PeriodCloseLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
