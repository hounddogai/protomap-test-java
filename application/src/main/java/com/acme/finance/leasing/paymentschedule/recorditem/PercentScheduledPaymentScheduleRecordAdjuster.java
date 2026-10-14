package com.acme.finance.leasing.paymentschedule.recorditem;

public record PercentScheduledPaymentScheduleRecordAdjuster(
        double percent) implements ScheduledPaymentScheduleRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledPaymentScheduleRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
