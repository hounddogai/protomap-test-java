package com.acme.finance.regreport.statutoryreturn.estimate;

public record CapStatutoryReturnScheduleAdjuster(double cap) implements StatutoryReturnScheduleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnSchedule item, double value) {
        return Math.min(value, cap);
    }
}
