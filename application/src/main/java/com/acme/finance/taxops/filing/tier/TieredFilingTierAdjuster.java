package com.acme.finance.taxops.filing.tier;

import java.util.List;

public record TieredFilingTierAdjuster(List<Double> bounds, List<Double> rates) implements FilingTierFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FilingTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
