package com.acme.finance.leasing.paymentschedule.group;

public record PaymentScheduleLedgerSequenceOffsetAdjuster(double weight) implements PaymentScheduleLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleLedger item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
