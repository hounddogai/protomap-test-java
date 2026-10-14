package com.acme.finance.leasing.amortization.cycle;

import java.util.List;

public record TieredStrictAmortizationRecordAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StrictAmortizationRecordFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictAmortizationRecord item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
