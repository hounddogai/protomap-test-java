package com.acme.finance.leasing.rightofuse.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingRightOfUseAllocationAdjuster(double step) implements PendingRightOfUseAllocationModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingRightOfUseAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
