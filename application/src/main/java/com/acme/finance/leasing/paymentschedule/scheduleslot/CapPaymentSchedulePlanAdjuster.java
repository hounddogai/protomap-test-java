package com.acme.finance.leasing.paymentschedule.scheduleslot;

public record CapPaymentSchedulePlanAdjuster(double cap) implements PaymentSchedulePlanStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PaymentSchedulePlan item, double value) {
        return Math.min(value, cap);
    }
}
