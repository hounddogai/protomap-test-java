package com.acme.finance.investor.fund.mapping;

import java.util.List;

public record TieredFundBaselineAdjuster(List<Double> bounds, List<Double> rates) implements FundBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FundBaseline item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
