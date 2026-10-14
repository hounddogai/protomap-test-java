package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.List;

public record TieredTieredStatutoryReturnAllocationAdjuster(
        List<Double> bounds,
        List<Double> rates) implements TieredStatutoryReturnAllocationStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(TieredStatutoryReturnAllocation item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
