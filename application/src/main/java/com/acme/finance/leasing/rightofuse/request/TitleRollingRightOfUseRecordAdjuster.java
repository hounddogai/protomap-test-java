package com.acme.finance.leasing.rightofuse.request;

import java.util.Map;

public record TitleRollingRightOfUseRecordAdjuster(Map<String, Double> factors) implements RollingRightOfUseRecordStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RollingRightOfUseRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
