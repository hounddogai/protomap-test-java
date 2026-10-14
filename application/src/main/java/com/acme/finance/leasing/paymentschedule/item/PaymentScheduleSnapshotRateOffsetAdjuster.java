package com.acme.finance.leasing.paymentschedule.item;

public record PaymentScheduleSnapshotRateOffsetAdjuster(double weight) implements PaymentScheduleSnapshotModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleSnapshot item, double value) {
        return value + item.getRate() * weight;
    }
}
