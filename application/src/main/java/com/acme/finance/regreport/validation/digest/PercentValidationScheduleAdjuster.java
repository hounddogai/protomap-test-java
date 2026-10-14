package com.acme.finance.regreport.validation.digest;

public record PercentValidationScheduleAdjuster(double percent) implements ValidationScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
