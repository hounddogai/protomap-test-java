package com.acme.finance.regreport.filing.profile;

import java.util.List;

public record TieredManualFilingTierAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ManualFilingTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ManualFilingTier item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
