package com.acme.finance.regreport.template.estimate;

import java.util.Map;

public record NameAdaptiveTemplateEstimateAdjuster(
        Map<String, Double> factors) implements AdaptiveTemplateEstimateFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(AdaptiveTemplateEstimate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
