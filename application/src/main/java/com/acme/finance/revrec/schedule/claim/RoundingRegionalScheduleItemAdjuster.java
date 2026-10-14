package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalScheduleItemAdjuster(double step) implements RegionalScheduleItemStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalScheduleItem item, double value) {
        return Numbers.roundTo(value, step);
    }
}
