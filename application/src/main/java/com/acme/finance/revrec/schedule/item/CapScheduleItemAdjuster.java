package com.acme.finance.revrec.schedule.item;

public record CapScheduleItemAdjuster(double cap) implements ScheduleItemModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleItem item, double value) {
        return Math.min(value, cap);
    }
}
