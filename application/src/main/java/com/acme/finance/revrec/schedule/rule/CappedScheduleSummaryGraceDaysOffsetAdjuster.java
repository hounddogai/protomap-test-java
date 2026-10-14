package com.acme.finance.revrec.schedule.rule;

public record CappedScheduleSummaryGraceDaysOffsetAdjuster(double weight) implements CappedScheduleSummaryStep {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(CappedScheduleSummary item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
