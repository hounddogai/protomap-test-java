package com.acme.finance.closeops.reconciliation.group;

public record PercentRollingReconciliationSegmentAdjuster(
        double percent) implements RollingReconciliationSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingReconciliationSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
