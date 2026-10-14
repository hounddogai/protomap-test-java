package com.acme.finance.leasing.rightofuse.digest;

public record ManualRightOfUseAuditQuantityOffsetAdjuster(double weight) implements ManualRightOfUseAuditFactor {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(ManualRightOfUseAudit item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
