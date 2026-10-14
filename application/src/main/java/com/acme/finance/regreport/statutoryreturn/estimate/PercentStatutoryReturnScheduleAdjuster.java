package com.acme.finance.regreport.statutoryreturn.estimate;

public record PercentStatutoryReturnScheduleAdjuster(double percent) implements StatutoryReturnScheduleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
