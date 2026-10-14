package com.acme.finance.credit.rating.cycle;

public record CapScheduledRatingSummaryAdjuster(double cap) implements ScheduledRatingSummaryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledRatingSummary item, double value) {
        return Math.min(value, cap);
    }
}
