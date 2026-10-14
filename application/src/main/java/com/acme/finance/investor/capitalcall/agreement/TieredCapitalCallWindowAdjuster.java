package com.acme.finance.investor.capitalcall.agreement;

import java.util.List;

public record TieredCapitalCallWindowAdjuster(
        List<Double> bounds,
        List<Double> rates) implements CapitalCallWindowAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(CapitalCallWindow item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
