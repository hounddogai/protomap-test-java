package com.acme.finance.closeops.periodclose.recorditem;

import java.util.List;

public record TieredSeasonalPeriodCloseRecordAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalPeriodCloseRecordAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalPeriodCloseRecord item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
