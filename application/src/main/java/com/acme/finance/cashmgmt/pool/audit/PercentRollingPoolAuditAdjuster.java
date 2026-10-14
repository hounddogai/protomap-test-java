package com.acme.finance.cashmgmt.pool.audit;

public record PercentRollingPoolAuditAdjuster(double percent) implements RollingPoolAuditAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingPoolAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
