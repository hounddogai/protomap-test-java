package com.acme.finance.regreport.validation.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingValidationScheduleAdjuster(double step) implements ValidationScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ValidationSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
