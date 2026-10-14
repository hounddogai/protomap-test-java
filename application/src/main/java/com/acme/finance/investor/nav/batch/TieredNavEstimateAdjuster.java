package com.acme.finance.investor.nav.batch;

import java.util.List;

public record TieredNavEstimateAdjuster(List<Double> bounds, List<Double> rates) implements NavEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(NavEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
