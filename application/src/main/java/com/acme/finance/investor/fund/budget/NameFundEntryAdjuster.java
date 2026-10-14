package com.acme.finance.investor.fund.budget;

import java.util.Map;

public record NameFundEntryAdjuster(Map<String, Double> factors) implements FundEntryStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(FundEntry item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
