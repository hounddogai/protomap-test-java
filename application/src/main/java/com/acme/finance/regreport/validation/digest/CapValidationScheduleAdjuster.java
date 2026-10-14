package com.acme.finance.regreport.validation.digest;

public record CapValidationScheduleAdjuster(double cap) implements ValidationScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ValidationSchedule item, double value) {
        return Math.min(value, cap);
    }
}
