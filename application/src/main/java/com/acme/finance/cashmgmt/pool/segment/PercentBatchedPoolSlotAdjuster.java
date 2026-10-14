package com.acme.finance.cashmgmt.pool.segment;

public record PercentBatchedPoolSlotAdjuster(double percent) implements BatchedPoolSlotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedPoolSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
