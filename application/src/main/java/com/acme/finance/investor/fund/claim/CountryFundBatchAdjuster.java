package com.acme.finance.investor.fund.claim;

import java.util.Map;

public record CountryFundBatchAdjuster(Map<String, Double> factors) implements FundBatchModifier {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(FundBatch item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
