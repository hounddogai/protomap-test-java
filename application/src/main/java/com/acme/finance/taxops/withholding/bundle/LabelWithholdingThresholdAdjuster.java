package com.acme.finance.taxops.withholding.bundle;

import java.util.Map;

public record LabelWithholdingThresholdAdjuster(Map<String, Double> factors) implements WithholdingThresholdAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(WithholdingThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
