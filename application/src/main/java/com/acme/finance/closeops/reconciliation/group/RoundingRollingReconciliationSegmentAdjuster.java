package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingReconciliationSegmentAdjuster(double step) implements RollingReconciliationSegmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingReconciliationSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
