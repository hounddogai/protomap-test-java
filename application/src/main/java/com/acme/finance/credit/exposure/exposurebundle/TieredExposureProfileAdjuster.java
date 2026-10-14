package com.acme.finance.credit.exposure.exposurebundle;

import java.util.List;

public record TieredExposureProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ExposureProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ExposureProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
