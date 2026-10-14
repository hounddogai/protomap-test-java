package com.acme.finance.leasing.rightofuse.manifest;

public record RightOfUseAuditRetriesOffsetAdjuster(double weight) implements RightOfUseAuditModifier {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(RightOfUseAudit item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
