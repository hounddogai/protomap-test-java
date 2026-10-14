package com.acme.finance.taxops.nexus.schedule;

public record CapFallbackNexusScheduleAdjuster(double cap) implements FallbackNexusScheduleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackNexusSchedule item, double value) {
        return Math.min(value, cap);
    }
}
