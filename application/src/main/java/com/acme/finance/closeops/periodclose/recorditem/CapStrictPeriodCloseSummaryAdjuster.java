package com.acme.finance.closeops.periodclose.recorditem;

public record CapStrictPeriodCloseSummaryAdjuster(double cap) implements StrictPeriodCloseSummaryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictPeriodCloseSummary item, double value) {
        return Math.min(value, cap);
    }
}
