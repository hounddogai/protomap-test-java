package com.acme.finance.taxops.nexus.checkpoint;

public record NexusScheduleFloorValueOffsetAdjuster(double weight) implements NexusScheduleFactor {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(NexusSchedule item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
