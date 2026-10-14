package com.acme.finance.investor.fund.target;

import java.util.Map;

public record LabelFundMappingAdjuster(Map<String, Double> factors) implements FundMappingAdjuster {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FundMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
