package com.acme.finance.regreport.template.estimate;

import java.util.List;

public record TieredAdaptiveTemplateEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AdaptiveTemplateEstimateFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AdaptiveTemplateEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
