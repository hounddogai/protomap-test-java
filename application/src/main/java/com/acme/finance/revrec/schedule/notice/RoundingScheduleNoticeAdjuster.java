package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleNoticeAdjuster(double step) implements ScheduleNoticeModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
