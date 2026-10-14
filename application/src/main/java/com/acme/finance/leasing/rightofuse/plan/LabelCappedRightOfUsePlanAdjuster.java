package com.acme.finance.leasing.rightofuse.plan;

import java.util.Map;

public record LabelCappedRightOfUsePlanAdjuster(Map<String, Double> factors) implements CappedRightOfUsePlanFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(CappedRightOfUsePlan item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
