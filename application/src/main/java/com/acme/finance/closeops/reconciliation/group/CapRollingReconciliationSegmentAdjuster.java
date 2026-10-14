package com.acme.finance.closeops.reconciliation.group;

public record CapRollingReconciliationSegmentAdjuster(double cap) implements RollingReconciliationSegmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingReconciliationSegment item, double value) {
        return Math.min(value, cap);
    }
}
