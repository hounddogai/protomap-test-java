package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRenewalScheduleAdjuster(double step) implements RenewalScheduleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RenewalSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
