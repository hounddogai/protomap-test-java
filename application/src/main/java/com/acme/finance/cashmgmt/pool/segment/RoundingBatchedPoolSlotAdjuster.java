package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedPoolSlotAdjuster(double step) implements BatchedPoolSlotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedPoolSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
