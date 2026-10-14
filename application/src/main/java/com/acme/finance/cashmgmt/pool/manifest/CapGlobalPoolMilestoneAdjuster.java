package com.acme.finance.cashmgmt.pool.manifest;

public record CapGlobalPoolMilestoneAdjuster(double cap) implements GlobalPoolMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalPoolMilestone item, double value) {
        return Math.min(value, cap);
    }
}
