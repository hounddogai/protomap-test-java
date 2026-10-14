package com.acme.finance.fpna.driver.summary;

public record CapPrimaryDriverScheduleAdjuster(double cap) implements PrimaryDriverScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryDriverSchedule item, double value) {
        return Math.min(value, cap);
    }
}
