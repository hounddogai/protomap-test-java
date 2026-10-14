package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.List;

public record TieredSeasonalStatutoryReturnGroupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalStatutoryReturnGroupFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalStatutoryReturnGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
