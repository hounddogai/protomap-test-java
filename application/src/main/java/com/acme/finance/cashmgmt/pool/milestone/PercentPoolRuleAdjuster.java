package com.acme.finance.cashmgmt.pool.milestone;

public record PercentPoolRuleAdjuster(double percent) implements PoolRuleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PoolRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
