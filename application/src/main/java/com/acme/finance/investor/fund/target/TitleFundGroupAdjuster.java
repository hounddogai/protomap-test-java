package com.acme.finance.investor.fund.target;

import java.util.Map;

public record TitleFundGroupAdjuster(Map<String, Double> factors) implements FundGroupFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(FundGroup item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
