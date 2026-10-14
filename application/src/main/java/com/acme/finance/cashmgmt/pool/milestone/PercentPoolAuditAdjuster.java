package com.acme.finance.cashmgmt.pool.milestone;

public record PercentPoolAuditAdjuster(double percent) implements PoolAuditModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PoolAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
