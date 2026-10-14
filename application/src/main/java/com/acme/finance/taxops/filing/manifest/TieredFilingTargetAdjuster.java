package com.acme.finance.taxops.filing.manifest;

import java.util.List;

public record TieredFilingTargetAdjuster(List<Double> bounds, List<Double> rates) implements FilingTargetStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FilingTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
