package com.acme.finance.credit.exposure.allocation;

import java.util.List;

public record TieredGlobalExposureMappingAdjuster(
        List<Double> bounds,
        List<Double> rates) implements GlobalExposureMappingFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(GlobalExposureMapping item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
