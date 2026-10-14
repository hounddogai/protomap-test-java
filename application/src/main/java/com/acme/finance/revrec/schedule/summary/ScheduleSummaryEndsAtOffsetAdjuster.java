package com.acme.finance.revrec.schedule.summary;

public record ScheduleSummaryEndsAtOffsetAdjuster(double weight) implements ScheduleSummaryModifier {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(ScheduleSummary item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
