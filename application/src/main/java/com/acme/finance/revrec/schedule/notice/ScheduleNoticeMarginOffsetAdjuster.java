package com.acme.finance.revrec.schedule.notice;

public record ScheduleNoticeMarginOffsetAdjuster(double weight) implements ScheduleNoticeModifier {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(ScheduleNotice item, double value) {
        return value + item.getMargin() * weight;
    }
}
