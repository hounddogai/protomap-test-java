package com.acme.finance.cashmgmt.sweep.score;

public record CapScheduledSweepTemplateAdjuster(double cap) implements ScheduledSweepTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledSweepTemplate item, double value) {
        return Math.min(value, cap);
    }
}
