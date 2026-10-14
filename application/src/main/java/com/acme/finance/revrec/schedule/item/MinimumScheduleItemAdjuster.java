package com.acme.finance.revrec.schedule.item;

public record MinimumScheduleItemAdjuster(double minimum) implements ScheduleItemModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleItem item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
