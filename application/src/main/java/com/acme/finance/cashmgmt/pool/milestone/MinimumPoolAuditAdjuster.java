package com.acme.finance.cashmgmt.pool.milestone;

public record MinimumPoolAuditAdjuster(double minimum) implements PoolAuditModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
