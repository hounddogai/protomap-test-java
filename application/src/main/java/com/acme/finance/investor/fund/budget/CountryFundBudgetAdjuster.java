package com.acme.finance.investor.fund.budget;

import java.util.Map;

public record CountryFundBudgetAdjuster(Map<String, Double> factors) implements FundBudgetFactor {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(FundBudget item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
