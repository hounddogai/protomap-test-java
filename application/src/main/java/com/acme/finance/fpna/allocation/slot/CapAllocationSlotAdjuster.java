package com.acme.finance.fpna.allocation.slot;

public record CapAllocationSlotAdjuster(double cap) implements AllocationSlotAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationSlot item, double value) {
        return Math.min(value, cap);
    }
}
