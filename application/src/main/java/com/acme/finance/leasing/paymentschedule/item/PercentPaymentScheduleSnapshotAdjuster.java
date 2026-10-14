package com.acme.finance.leasing.paymentschedule.item;

public record PercentPaymentScheduleSnapshotAdjuster(double percent) implements PaymentScheduleSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PaymentScheduleSnapshot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
