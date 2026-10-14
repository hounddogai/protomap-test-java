package com.acme.finance.investor.fund.variance;

import java.util.Map;

public record CategoryScheduledFundVarianceAdjuster(
        Map<String, Double> factors) implements ScheduledFundVarianceFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ScheduledFundVariance item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
