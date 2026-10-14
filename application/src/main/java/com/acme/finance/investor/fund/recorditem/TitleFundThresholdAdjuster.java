package com.acme.finance.investor.fund.recorditem;

import java.util.Map;

public record TitleFundThresholdAdjuster(Map<String, Double> factors) implements FundThresholdStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FundThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
