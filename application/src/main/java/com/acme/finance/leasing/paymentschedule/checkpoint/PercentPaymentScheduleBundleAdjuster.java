package com.acme.finance.leasing.paymentschedule.checkpoint;

public record PercentPaymentScheduleBundleAdjuster(double percent) implements PaymentScheduleBundleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PaymentScheduleBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
