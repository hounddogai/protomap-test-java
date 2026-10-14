package com.acme.finance.credit.exposure.exposurebundle;

import java.util.List;

public record TieredFallbackExposureMappingAdjuster(
        List<Double> bounds,
        List<Double> rates) implements FallbackExposureMappingModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FallbackExposureMapping item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
