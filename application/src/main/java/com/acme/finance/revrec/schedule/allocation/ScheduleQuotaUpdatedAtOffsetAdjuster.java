package com.acme.finance.revrec.schedule.allocation;

public record ScheduleQuotaUpdatedAtOffsetAdjuster(double weight) implements ScheduleQuotaFactor {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(ScheduleQuota item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
