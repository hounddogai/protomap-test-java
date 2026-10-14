package com.acme.finance.revrec.schedule.schedulebatch;

public record PercentLegacyScheduleManifestAdjuster(double percent) implements LegacyScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyScheduleManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
