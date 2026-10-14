package com.acme.finance.investor.fund.summary;

import java.util.List;

public record TieredFundDigestAdjuster(List<Double> bounds, List<Double> rates) implements FundDigestModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(FundDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
