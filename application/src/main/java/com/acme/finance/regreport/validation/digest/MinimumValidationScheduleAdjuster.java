package com.acme.finance.regreport.validation.digest;

public record MinimumValidationScheduleAdjuster(double minimum) implements ValidationScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ValidationSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
