package com.acme.finance.revrec.schedule.allocation;

public record PercentScheduleQuotaAdjuster(double percent) implements ScheduleQuotaFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduleQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
