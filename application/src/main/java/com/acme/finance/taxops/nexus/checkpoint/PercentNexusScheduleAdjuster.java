package com.acme.finance.taxops.nexus.checkpoint;

public record PercentNexusScheduleAdjuster(double percent) implements NexusScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NexusSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
