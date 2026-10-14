package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackNexusScheduleAdjuster(double step) implements FallbackNexusScheduleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackNexusSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
