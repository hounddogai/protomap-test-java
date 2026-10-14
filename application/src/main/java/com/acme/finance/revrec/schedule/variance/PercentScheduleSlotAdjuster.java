package com.acme.finance.revrec.schedule.variance;

public record PercentScheduleSlotAdjuster(double percent) implements ScheduleSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduleSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
