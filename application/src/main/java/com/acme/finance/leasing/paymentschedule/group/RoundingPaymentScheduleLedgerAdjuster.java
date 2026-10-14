package com.acme.finance.leasing.paymentschedule.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPaymentScheduleLedgerAdjuster(double step) implements PaymentScheduleLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PaymentScheduleLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
