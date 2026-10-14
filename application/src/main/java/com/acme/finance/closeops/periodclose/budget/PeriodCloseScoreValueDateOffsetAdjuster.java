package com.acme.finance.closeops.periodclose.budget;

public record PeriodCloseScoreValueDateOffsetAdjuster(double weight) implements PeriodCloseScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseScore item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
