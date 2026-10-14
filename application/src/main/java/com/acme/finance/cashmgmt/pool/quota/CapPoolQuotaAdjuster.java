package com.acme.finance.cashmgmt.pool.quota;

public record CapPoolQuotaAdjuster(double cap) implements PoolQuotaFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolQuota item, double value) {
        return Math.min(value, cap);
    }
}
