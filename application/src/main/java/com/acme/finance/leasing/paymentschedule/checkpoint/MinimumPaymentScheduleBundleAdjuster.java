package com.acme.finance.leasing.paymentschedule.checkpoint;

public record MinimumPaymentScheduleBundleAdjuster(double minimum) implements PaymentScheduleBundleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentScheduleBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
