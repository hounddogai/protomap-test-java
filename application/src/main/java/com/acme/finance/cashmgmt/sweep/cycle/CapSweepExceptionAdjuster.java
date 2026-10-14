package com.acme.finance.cashmgmt.sweep.cycle;

public record CapSweepExceptionAdjuster(double cap) implements SweepExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SweepException item, double value) {
        return Math.min(value, cap);
    }
}
