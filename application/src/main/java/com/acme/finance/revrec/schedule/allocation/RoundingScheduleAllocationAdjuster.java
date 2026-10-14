package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleAllocationAdjuster(double step) implements ScheduleAllocationStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
