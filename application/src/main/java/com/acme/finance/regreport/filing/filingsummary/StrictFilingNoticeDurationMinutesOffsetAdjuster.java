package com.acme.finance.regreport.filing.filingsummary;

public record StrictFilingNoticeDurationMinutesOffsetAdjuster(double weight) implements StrictFilingNoticeStep {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(StrictFilingNotice item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
