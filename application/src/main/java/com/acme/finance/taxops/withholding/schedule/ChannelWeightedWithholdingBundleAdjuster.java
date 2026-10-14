package com.acme.finance.taxops.withholding.schedule;

import java.util.Map;

public record ChannelWeightedWithholdingBundleAdjuster(
        Map<String, Double> factors) implements WeightedWithholdingBundleAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(WeightedWithholdingBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
