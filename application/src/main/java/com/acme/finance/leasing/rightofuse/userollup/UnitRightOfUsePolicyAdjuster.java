package com.acme.finance.leasing.rightofuse.userollup;

import java.util.Map;

public record UnitRightOfUsePolicyAdjuster(Map<String, Double> factors) implements RightOfUsePolicyAdjuster {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(RightOfUsePolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
