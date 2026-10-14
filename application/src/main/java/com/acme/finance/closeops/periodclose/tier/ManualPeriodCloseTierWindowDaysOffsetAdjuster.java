package com.acme.finance.closeops.periodclose.tier;

public record ManualPeriodCloseTierWindowDaysOffsetAdjuster(double weight) implements ManualPeriodCloseTierModifier {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(ManualPeriodCloseTier item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
