package com.acme.finance.taxops.nexus.recorditem;

import java.util.List;

public record TieredNexusSlotAdjuster(List<Double> bounds, List<Double> rates) implements NexusSlotModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(NexusSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
