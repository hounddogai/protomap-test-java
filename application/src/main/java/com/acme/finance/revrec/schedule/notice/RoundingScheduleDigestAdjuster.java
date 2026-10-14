package com.acme.finance.revrec.schedule.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleDigestAdjuster(double step) implements ScheduleDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
