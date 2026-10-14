package com.acme.finance.revrec.schedule.schedulebatch;

public record MinimumLegacyScheduleManifestAdjuster(double minimum) implements LegacyScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyScheduleManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
