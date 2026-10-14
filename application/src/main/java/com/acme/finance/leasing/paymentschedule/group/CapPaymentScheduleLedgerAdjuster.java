package com.acme.finance.leasing.paymentschedule.group;

public record CapPaymentScheduleLedgerAdjuster(double cap) implements PaymentScheduleLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PaymentScheduleLedger item, double value) {
        return Math.min(value, cap);
    }
}
