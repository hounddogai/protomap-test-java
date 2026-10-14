package com.acme.finance.closeops.periodclose.closerule;

public record PeriodCloseThresholdWindowDaysOffsetAdjuster(double weight) implements PeriodCloseThresholdModifier {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseThreshold item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
