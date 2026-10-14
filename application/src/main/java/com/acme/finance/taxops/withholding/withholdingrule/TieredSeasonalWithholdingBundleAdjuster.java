package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.List;

public record TieredSeasonalWithholdingBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements SeasonalWithholdingBundleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(SeasonalWithholdingBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
