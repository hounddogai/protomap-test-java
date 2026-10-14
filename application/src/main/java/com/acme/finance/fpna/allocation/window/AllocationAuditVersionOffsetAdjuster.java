package com.acme.finance.fpna.allocation.window;

public record AllocationAuditVersionOffsetAdjuster(double weight) implements AllocationAuditStep {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(AllocationAudit item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
