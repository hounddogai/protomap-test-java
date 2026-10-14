package com.acme.finance.revrec.schedule.summary;

public record CapScheduleSummaryAdjuster(double cap) implements ScheduleSummaryModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleSummary item, double value) {
        return Math.min(value, cap);
    }
}
