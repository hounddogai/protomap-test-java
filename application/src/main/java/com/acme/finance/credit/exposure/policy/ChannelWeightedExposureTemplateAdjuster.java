package com.acme.finance.credit.exposure.policy;

import java.util.Map;

public record ChannelWeightedExposureTemplateAdjuster(
        Map<String, Double> factors) implements WeightedExposureTemplateFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(WeightedExposureTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
