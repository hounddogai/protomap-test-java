package com.acme.finance.credit.exposure.manifest;

import java.util.List;

public record TieredExposureAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ExposureAllocationStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ExposureAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
