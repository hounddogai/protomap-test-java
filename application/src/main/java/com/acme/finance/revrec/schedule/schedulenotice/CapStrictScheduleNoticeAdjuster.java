package com.acme.finance.revrec.schedule.schedulenotice;

public record CapStrictScheduleNoticeAdjuster(double cap) implements StrictScheduleNoticeFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictScheduleNotice item, double value) {
        return Math.min(value, cap);
    }
}
