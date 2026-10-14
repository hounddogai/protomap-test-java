package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyScheduleManifestAdjuster(double step) implements LegacyScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyScheduleManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
