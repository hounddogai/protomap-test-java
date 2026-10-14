package com.acme.finance.investor.nav.slot;

import java.util.List;

public record TieredSeasonalNavGroupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalNavGroupFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalNavGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
