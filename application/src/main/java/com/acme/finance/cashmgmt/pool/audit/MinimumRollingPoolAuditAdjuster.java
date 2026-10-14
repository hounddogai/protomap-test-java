package com.acme.finance.cashmgmt.pool.audit;

public record MinimumRollingPoolAuditAdjuster(double minimum) implements RollingPoolAuditAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingPoolAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
