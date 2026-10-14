package com.acme.finance.revrec.schedule.summary;

public record CapPrimaryScheduleScoreAdjuster(double cap) implements PrimaryScheduleScoreModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryScheduleScore item, double value) {
        return Math.min(value, cap);
    }
}
