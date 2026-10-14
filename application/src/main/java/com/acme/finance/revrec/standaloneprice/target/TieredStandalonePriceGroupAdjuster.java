package com.acme.finance.revrec.standaloneprice.target;

import java.util.List;

public record TieredStandalonePriceGroupAdjuster(
        List<Double> bounds,
        List<Double> rates) implements StandalonePriceGroupModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StandalonePriceGroup item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
