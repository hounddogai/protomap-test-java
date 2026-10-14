package com.acme.finance.regreport.filing.baseline;

public record MinimumFallbackFilingScheduleAdjuster(double minimum) implements FallbackFilingScheduleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackFilingSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
