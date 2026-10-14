package com.acme.finance.fpna.allocation.slot;

import java.util.List;

public record TieredAllocationSlotAdjuster(List<Double> bounds, List<Double> rates) implements AllocationSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AllocationSlot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
