package com.acme.finance.closeops.reconciliation.group;

public record RollingReconciliationSegmentThresholdOffsetAdjuster(
        double weight) implements RollingReconciliationSegmentFactor {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(RollingReconciliationSegment item, double value) {
        return value + item.getThreshold() * weight;
    }
}
