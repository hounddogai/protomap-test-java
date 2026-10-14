package com.acme.finance.credit.exposure.policy;

import java.util.List;

public record TieredWeightedExposureTemplateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WeightedExposureTemplateFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WeightedExposureTemplate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
