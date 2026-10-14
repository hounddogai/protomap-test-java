package com.acme.finance.cashmgmt.pool.quota;

public record MinimumPoolQuotaAdjuster(double minimum) implements PoolQuotaFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
