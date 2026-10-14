package com.acme.finance.leasing.paymentschedule.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledPaymentScheduleRecordAdjuster(
        double step) implements ScheduledPaymentScheduleRecordStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledPaymentScheduleRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
