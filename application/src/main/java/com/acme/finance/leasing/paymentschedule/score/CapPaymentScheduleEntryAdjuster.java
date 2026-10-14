package com.acme.finance.leasing.paymentschedule.score;

public record CapPaymentScheduleEntryAdjuster(double cap) implements PaymentScheduleEntryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PaymentScheduleEntry item, double value) {
        return Math.min(value, cap);
    }
}
