package com.acme.finance.regreport.statutoryreturn.score;

import java.util.List;

public record TieredPrimaryStatutoryReturnVarianceAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryStatutoryReturnVarianceStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryStatutoryReturnVariance item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
