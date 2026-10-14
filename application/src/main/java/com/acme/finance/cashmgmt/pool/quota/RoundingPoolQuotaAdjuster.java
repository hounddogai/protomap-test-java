package com.acme.finance.cashmgmt.pool.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolQuotaAdjuster(double step) implements PoolQuotaFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
