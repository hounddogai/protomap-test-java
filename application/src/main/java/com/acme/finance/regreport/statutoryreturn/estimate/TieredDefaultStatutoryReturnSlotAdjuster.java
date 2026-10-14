package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.List;

public record TieredDefaultStatutoryReturnSlotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements DefaultStatutoryReturnSlotFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DefaultStatutoryReturnSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
