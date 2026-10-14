package com.acme.finance.investor.nav.review;

import java.util.List;

public record TieredNavBundleAdjuster(List<Double> bounds, List<Double> rates) implements NavBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(NavBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
