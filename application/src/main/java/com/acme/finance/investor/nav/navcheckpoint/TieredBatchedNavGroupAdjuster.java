package com.acme.finance.investor.nav.navcheckpoint;

import java.util.List;

public record TieredBatchedNavGroupAdjuster(List<Double> bounds, List<Double> rates) implements BatchedNavGroupFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedNavGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
