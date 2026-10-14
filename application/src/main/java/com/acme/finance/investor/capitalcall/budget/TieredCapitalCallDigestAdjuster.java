package com.acme.finance.investor.capitalcall.budget;

import java.util.List;

public record TieredCapitalCallDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CapitalCallDigestFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CapitalCallDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
