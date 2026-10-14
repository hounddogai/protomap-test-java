package com.acme.finance.taxops.nexus.schedule;

public record FallbackNexusSchedulePriorityOffsetAdjuster(double weight) implements FallbackNexusScheduleFactor {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(FallbackNexusSchedule item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
