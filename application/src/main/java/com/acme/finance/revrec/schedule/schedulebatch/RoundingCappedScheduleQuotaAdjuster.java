package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedScheduleQuotaAdjuster(double step) implements CappedScheduleQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedScheduleQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
