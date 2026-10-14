package com.acme.finance.cashmgmt.sweep.proposal;

public record CapSweepAdjustmentAdjuster(double cap) implements SweepAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SweepAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
