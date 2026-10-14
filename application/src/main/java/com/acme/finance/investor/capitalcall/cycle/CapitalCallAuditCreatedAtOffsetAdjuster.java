package com.acme.finance.investor.capitalcall.cycle;

public record CapitalCallAuditCreatedAtOffsetAdjuster(double weight) implements CapitalCallAuditAdjuster {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(CapitalCallAudit item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
