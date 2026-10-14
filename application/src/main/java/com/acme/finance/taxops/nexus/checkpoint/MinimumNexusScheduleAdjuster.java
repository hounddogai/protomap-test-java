package com.acme.finance.taxops.nexus.checkpoint;

public record MinimumNexusScheduleAdjuster(double minimum) implements NexusScheduleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NexusSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
