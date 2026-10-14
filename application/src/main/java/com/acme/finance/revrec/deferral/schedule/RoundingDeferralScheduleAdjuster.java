package com.acme.finance.revrec.deferral.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDeferralScheduleAdjuster(double step) implements DeferralScheduleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DeferralSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
