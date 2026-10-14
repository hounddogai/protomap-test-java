package com.acme.finance.leasing.rightofuse.useplan;

public record LegacyRightOfUseAuditEndsAtOffsetAdjuster(double weight) implements LegacyRightOfUseAuditFactor {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(LegacyRightOfUseAudit item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
