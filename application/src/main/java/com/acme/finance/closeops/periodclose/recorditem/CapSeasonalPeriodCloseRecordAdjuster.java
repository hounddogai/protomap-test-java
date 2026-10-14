package com.acme.finance.closeops.periodclose.recorditem;

public record CapSeasonalPeriodCloseRecordAdjuster(double cap) implements SeasonalPeriodCloseRecordAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalPeriodCloseRecord item, double value) {
        return Math.min(value, cap);
    }
}
