package com.acme.finance.fpna.planversion.slot;

public record CapBatchedPlanVersionSlotAdjuster(double cap) implements BatchedPlanVersionSlotAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedPlanVersionSlot item, double value) {
        return Math.min(value, cap);
    }
}
