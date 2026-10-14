package com.acme.finance.credit.exposure.group;

import java.util.List;

public record TieredExposureGroupAdjuster(List<Double> bounds, List<Double> rates) implements ExposureGroupAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ExposureGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
