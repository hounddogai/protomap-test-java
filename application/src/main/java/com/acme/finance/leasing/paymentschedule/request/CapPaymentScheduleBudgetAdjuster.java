package com.acme.finance.leasing.paymentschedule.request;

public record CapPaymentScheduleBudgetAdjuster(double cap) implements PaymentScheduleBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PaymentScheduleBudget item, double value) {
        return Math.min(value, cap);
    }
}
