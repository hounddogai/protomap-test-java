package com.acme.finance.regreport.filing.filingbaseline;

import java.util.Map;

public record LabelRollingFilingBaselineAdjuster(Map<String, Double> factors) implements RollingFilingBaselineFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(RollingFilingBaseline item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
