package com.acme.finance.fpna.allocation.slot;

public record PercentAllocationSlotAdjuster(double percent) implements AllocationSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
