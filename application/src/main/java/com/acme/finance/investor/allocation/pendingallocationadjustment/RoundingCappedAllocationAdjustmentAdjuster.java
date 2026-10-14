package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedAllocationAdjustmentAdjuster(double step) implements CappedAllocationAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedAllocationAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
