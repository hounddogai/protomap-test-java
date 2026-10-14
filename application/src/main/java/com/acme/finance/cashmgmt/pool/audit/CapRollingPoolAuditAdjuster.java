package com.acme.finance.cashmgmt.pool.audit;

public record CapRollingPoolAuditAdjuster(double cap) implements RollingPoolAuditAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingPoolAudit item, double value) {
        return Math.min(value, cap);
    }
}
