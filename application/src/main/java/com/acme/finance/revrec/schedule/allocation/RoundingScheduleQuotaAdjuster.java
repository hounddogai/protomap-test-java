package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleQuotaAdjuster(double step) implements ScheduleQuotaFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
