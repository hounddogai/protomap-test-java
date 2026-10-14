package com.acme.finance.cashmgmt.pool.segment;

public record CapBatchedPoolSlotAdjuster(double cap) implements BatchedPoolSlotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedPoolSlot item, double value) {
        return Math.min(value, cap);
    }
}
