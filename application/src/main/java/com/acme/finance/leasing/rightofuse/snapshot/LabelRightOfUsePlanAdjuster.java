package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.Map;

public record LabelRightOfUsePlanAdjuster(Map<String, Double> factors) implements RightOfUsePlanModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RightOfUsePlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
