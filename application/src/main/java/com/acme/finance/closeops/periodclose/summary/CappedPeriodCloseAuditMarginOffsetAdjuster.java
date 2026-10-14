package com.acme.finance.closeops.periodclose.summary;

public record CappedPeriodCloseAuditMarginOffsetAdjuster(double weight) implements CappedPeriodCloseAuditAdjuster {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(CappedPeriodCloseAudit item, double value) {
        return value + item.getMargin() * weight;
    }
}
