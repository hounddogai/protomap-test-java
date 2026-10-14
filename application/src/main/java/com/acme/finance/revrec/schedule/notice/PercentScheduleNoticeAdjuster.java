package com.acme.finance.revrec.schedule.notice;

public record PercentScheduleNoticeAdjuster(double percent) implements ScheduleNoticeModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduleNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
