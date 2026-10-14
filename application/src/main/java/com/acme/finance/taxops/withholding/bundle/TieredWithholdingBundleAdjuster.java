package com.acme.finance.taxops.withholding.bundle;

import java.util.List;

public record TieredWithholdingBundleAdjuster(
        List<Double> bounds,
        List<Double> rates) implements WithholdingBundleFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(WithholdingBundle item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
