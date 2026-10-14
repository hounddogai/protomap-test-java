package com.acme.finance.revrec.schedule.notice;

public record CapScheduleNoticeAdjuster(double cap) implements ScheduleNoticeModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduleNotice item, double value) {
        return Math.min(value, cap);
    }
}
