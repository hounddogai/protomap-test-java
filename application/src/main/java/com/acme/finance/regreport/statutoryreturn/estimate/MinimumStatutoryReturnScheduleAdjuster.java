package com.acme.finance.regreport.statutoryreturn.estimate;

public record MinimumStatutoryReturnScheduleAdjuster(double minimum) implements StatutoryReturnScheduleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StatutoryReturnSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
