package com.acme.finance.leasing.paymentschedule.recorditem;

public record MinimumScheduledPaymentScheduleRecordAdjuster(
        double minimum) implements ScheduledPaymentScheduleRecordStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ScheduledPaymentScheduleRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
