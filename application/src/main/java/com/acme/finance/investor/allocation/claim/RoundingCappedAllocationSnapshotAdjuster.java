package com.acme.finance.investor.allocation.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedAllocationSnapshotAdjuster(double step) implements CappedAllocationSnapshotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedAllocationSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
