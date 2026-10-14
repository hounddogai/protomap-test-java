package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationSlotAdjuster(double step) implements AllocationSlotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
