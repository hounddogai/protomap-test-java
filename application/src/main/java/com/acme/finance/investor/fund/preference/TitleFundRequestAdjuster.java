package com.acme.finance.investor.fund.preference;

import java.util.Map;

public record TitleFundRequestAdjuster(Map<String, Double> factors) implements FundRequestStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FundRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
