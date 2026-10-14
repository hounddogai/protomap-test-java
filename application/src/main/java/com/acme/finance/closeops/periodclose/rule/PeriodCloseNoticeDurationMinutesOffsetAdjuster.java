package com.acme.finance.closeops.periodclose.rule;

public record PeriodCloseNoticeDurationMinutesOffsetAdjuster(double weight) implements PeriodCloseNoticeModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseNotice item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
