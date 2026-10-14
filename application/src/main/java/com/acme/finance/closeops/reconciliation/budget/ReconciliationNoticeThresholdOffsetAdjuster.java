package com.acme.finance.closeops.reconciliation.budget;

public record ReconciliationNoticeThresholdOffsetAdjuster(double weight) implements ReconciliationNoticeStep {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(ReconciliationNotice item, double value) {
        return value + item.getThreshold() * weight;
    }
}
