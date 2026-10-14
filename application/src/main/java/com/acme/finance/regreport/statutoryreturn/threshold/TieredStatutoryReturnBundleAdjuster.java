package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.List;

public record TieredStatutoryReturnBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StatutoryReturnBundleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StatutoryReturnBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
