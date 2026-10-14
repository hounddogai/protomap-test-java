package com.acme.finance.closeops.periodclose.summary;

public record CapPeriodCloseSummaryAdjuster(double cap) implements PeriodCloseSummaryFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseSummary item, double value) {
        return Math.min(value, cap);
    }
}
