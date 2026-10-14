package com.acme.finance.leasing.rightofuse.metric;

import java.util.Map;

public record NameRightOfUseBundleAdjuster(Map<String, Double> factors) implements RightOfUseBundleAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RightOfUseBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
