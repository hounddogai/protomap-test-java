package com.acme.finance.fpna.variance.variancethreshold;

import java.util.Map;

public record LabelScheduledVarianceThresholdAdjuster(
        Map<String, Double> factors) implements ScheduledVarianceThresholdStep {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(ScheduledVarianceThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
