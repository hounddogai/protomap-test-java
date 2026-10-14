package com.acme.finance.leasing.paymentschedule.scheduleslot;

public record CapPaymentScheduleExceptionAdjuster(double cap) implements PaymentScheduleExceptionStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PaymentScheduleException item, double value) {
        return Math.min(value, cap);
    }
}
