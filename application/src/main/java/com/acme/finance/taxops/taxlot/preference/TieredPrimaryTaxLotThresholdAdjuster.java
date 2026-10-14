package com.acme.finance.taxops.taxlot.preference;

import java.util.List;

public record TieredPrimaryTaxLotThresholdAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryTaxLotThresholdStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryTaxLotThreshold item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
