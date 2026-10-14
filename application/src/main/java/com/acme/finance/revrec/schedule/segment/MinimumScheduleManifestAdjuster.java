package com.acme.finance.revrec.schedule.segment;

public record MinimumScheduleManifestAdjuster(double minimum) implements ScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduleManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
