package com.acme.finance.leasing.paymentschedule.recorditem;

public record ScheduledPaymentScheduleRecordRetriesOffsetAdjuster(
        double weight) implements ScheduledPaymentScheduleRecordStep {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(ScheduledPaymentScheduleRecord item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
