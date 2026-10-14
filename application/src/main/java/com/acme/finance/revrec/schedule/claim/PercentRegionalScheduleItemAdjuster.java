package com.acme.finance.revrec.schedule.claim;

public record PercentRegionalScheduleItemAdjuster(double percent) implements RegionalScheduleItemStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalScheduleItem item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
