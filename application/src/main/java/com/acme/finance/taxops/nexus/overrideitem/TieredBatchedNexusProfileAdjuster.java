package com.acme.finance.taxops.nexus.overrideitem;

import java.util.List;

public record TieredBatchedNexusProfileAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedNexusProfileAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedNexusProfile item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
