package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.List;

public record TieredRegionalStatutoryReturnTargetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RegionalStatutoryReturnTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RegionalStatutoryReturnTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
