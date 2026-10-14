package com.acme.finance.revrec.schedule.schedulebatch;

public record CapCappedScheduleQuotaAdjuster(double cap) implements CappedScheduleQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedScheduleQuota item, double value) {
        return Math.min(value, cap);
    }
}
