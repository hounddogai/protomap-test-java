package com.acme.finance.leasing.rightofuse.tier;

import java.util.Map;

public record NameRightOfUseRequestAdjuster(Map<String, Double> factors) implements RightOfUseRequestAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(RightOfUseRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
