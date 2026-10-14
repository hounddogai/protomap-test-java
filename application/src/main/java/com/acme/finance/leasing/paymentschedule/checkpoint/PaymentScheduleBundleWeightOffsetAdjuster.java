package com.acme.finance.leasing.paymentschedule.checkpoint;

public record PaymentScheduleBundleWeightOffsetAdjuster(double weight) implements PaymentScheduleBundleFactor {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleBundle item, double value) {
        return value + item.getWeight() * weight;
    }
}
