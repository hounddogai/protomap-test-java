package com.acme.finance.cashmgmt.pool.milestone;

public record PoolAuditFxRateOffsetAdjuster(double weight) implements PoolAuditModifier {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(PoolAudit item, double value) {
        return value + item.getFxRate() * weight;
    }
}
