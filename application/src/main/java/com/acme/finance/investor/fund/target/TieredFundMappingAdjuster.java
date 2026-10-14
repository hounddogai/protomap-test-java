package com.acme.finance.investor.fund.target;

import java.util.List;

public record TieredFundMappingAdjuster(List<Double> bounds, List<Double> rates) implements FundMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FundMapping item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
