package com.acme.finance.revrec.schedule.item;

public record PercentScheduleItemAdjuster(double percent) implements ScheduleItemModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduleItem item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
