package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.List;

public record TieredStandalonePriceAdjustmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StandalonePriceAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StandalonePriceAdjustment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
