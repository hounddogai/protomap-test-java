package com.acme.finance.fpna.driver.rule;

import java.util.List;

public record TieredStrictDriverLedgerAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictDriverLedgerStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictDriverLedger item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
