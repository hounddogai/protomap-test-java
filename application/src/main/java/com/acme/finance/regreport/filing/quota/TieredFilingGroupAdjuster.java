package com.acme.finance.regreport.filing.quota;

import java.util.List;

public record TieredFilingGroupAdjuster(List<Double> bounds, List<Double> rates) implements FilingGroupFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FilingGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
