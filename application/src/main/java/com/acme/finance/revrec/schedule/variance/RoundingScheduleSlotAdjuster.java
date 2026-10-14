package com.acme.finance.revrec.schedule.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleSlotAdjuster(double step) implements ScheduleSlotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
