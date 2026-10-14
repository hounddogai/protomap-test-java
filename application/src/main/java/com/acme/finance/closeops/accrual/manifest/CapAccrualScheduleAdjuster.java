package com.acme.finance.closeops.accrual.manifest;

public record CapAccrualScheduleAdjuster(double cap) implements AccrualScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AccrualSchedule item, double value) {
        return Math.min(value, cap);
    }
}
