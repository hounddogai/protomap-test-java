package com.acme.finance.revrec.schedule.rule;

public record CapPendingScheduleOverrideAdjuster(double cap) implements PendingScheduleOverrideStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingScheduleOverride item, double value) {
        return Math.min(value, cap);
    }
}
