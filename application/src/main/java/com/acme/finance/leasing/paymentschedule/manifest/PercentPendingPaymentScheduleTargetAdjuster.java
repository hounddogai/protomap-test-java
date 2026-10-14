package com.acme.finance.leasing.paymentschedule.manifest;

public record PercentPendingPaymentScheduleTargetAdjuster(
        double percent) implements PendingPaymentScheduleTargetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingPaymentScheduleTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
