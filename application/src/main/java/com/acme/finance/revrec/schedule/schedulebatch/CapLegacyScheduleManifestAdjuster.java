package com.acme.finance.revrec.schedule.schedulebatch;

public record CapLegacyScheduleManifestAdjuster(double cap) implements LegacyScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyScheduleManifest item, double value) {
        return Math.min(value, cap);
    }
}
