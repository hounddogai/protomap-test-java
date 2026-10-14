package com.acme.finance.closeops.periodclose.variance;

public record PeriodClosePolicyWindowDaysOffsetAdjuster(double weight) implements PeriodClosePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(PeriodClosePolicy item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
