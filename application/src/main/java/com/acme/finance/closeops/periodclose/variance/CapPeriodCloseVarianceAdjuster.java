package com.acme.finance.closeops.periodclose.variance;

public record CapPeriodCloseVarianceAdjuster(double cap) implements PeriodCloseVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PeriodCloseVariance item, double value) {
        return Math.min(value, cap);
    }
}
