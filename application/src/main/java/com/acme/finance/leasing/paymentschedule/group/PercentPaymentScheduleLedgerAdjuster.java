package com.acme.finance.leasing.paymentschedule.group;

public record PercentPaymentScheduleLedgerAdjuster(double percent) implements PaymentScheduleLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PaymentScheduleLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
