package com.acme.finance.fpna.driver.summary;

import java.util.Map;

public record LabelAdaptiveDriverWindowAdjuster(Map<String, Double> factors) implements AdaptiveDriverWindowAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(AdaptiveDriverWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
