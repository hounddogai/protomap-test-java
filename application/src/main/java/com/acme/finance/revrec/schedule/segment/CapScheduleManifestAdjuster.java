package com.acme.finance.revrec.schedule.segment;

public record CapScheduleManifestAdjuster(double cap) implements ScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleManifest item, double value) {
        return Math.min(value, cap);
    }
}
