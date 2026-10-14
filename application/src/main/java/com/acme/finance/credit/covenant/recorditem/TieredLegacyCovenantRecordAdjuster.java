package com.acme.finance.credit.covenant.recorditem;

import java.util.List;

public record TieredLegacyCovenantRecordAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LegacyCovenantRecordAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LegacyCovenantRecord item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
