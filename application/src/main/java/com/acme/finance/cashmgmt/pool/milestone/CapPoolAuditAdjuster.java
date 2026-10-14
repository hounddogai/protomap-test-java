package com.acme.finance.cashmgmt.pool.milestone;

public record CapPoolAuditAdjuster(double cap) implements PoolAuditModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolAudit item, double value) {
        return Math.min(value, cap);
    }
}
