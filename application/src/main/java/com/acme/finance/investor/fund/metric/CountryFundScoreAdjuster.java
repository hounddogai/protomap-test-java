package com.acme.finance.investor.fund.metric;

import java.util.Map;

public record CountryFundScoreAdjuster(Map<String, Double> factors) implements FundScoreStep {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(FundScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
