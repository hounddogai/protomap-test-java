package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusScheduleAdjuster(double step) implements NexusScheduleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
