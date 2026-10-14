package com.acme.finance.revrec.schedule.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleManifestAdjuster(double step) implements ScheduleManifestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
