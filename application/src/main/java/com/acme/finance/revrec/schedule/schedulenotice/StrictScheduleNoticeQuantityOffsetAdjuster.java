package com.acme.finance.revrec.schedule.schedulenotice;

public record StrictScheduleNoticeQuantityOffsetAdjuster(double weight) implements StrictScheduleNoticeFactor {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(StrictScheduleNotice item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
