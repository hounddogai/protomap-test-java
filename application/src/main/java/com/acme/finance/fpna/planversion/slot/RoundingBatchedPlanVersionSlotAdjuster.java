package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedPlanVersionSlotAdjuster(double step) implements BatchedPlanVersionSlotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedPlanVersionSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
