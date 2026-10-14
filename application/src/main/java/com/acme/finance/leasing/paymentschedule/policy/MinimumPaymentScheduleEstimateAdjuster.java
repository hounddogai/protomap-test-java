package com.acme.finance.leasing.paymentschedule.policy;

public record MinimumPaymentScheduleEstimateAdjuster(double minimum) implements PaymentScheduleEstimateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentScheduleEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
