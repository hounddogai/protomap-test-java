package com.acme.finance.cashmgmt.pool.manifest;

public record CapPoolPlanAdjuster(double cap) implements PoolPlanModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PoolPlan item, double value) {
        return Math.min(value, cap);
    }
}
