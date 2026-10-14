package com.acme.finance.investor.fund.recorditem;

import java.util.List;

public record TieredFundRecordAdjuster(List<Double> bounds, List<Double> rates) implements FundRecordFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FundRecord item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
