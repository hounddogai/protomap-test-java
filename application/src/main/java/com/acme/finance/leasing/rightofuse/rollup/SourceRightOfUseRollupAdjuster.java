package com.acme.finance.leasing.rightofuse.rollup;

import java.util.Map;

public record SourceRightOfUseRollupAdjuster(Map<String, Double> factors) implements RightOfUseRollupAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(RightOfUseRollup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
