package com.acme.finance.cashmgmt.sweep.bundle;

public record CapSweepClaimAdjuster(double cap) implements SweepClaimAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SweepClaim item, double value) {
        return Math.min(value, cap);
    }
}
