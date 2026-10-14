package com.acme.finance.credit.covenant.preference;

import java.util.List;

public record TieredManualCovenantTierAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ManualCovenantTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ManualCovenantTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
