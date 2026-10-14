package com.acme.finance.investor.fund.proposal;

import java.util.Map;

public record SourceRollingFundWindowAdjuster(Map<String, Double> factors) implements RollingFundWindowAdjuster {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(RollingFundWindow item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
