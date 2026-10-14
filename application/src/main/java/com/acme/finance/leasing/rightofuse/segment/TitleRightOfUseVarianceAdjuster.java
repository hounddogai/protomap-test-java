package com.acme.finance.leasing.rightofuse.segment;

import java.util.Map;

public record TitleRightOfUseVarianceAdjuster(Map<String, Double> factors) implements RightOfUseVarianceModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(RightOfUseVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
