package com.acme.finance.leasing.paymentschedule.policy;

public record CapPaymentScheduleEstimateAdjuster(double cap) implements PaymentScheduleEstimateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PaymentScheduleEstimate item, double value) {
        return Math.min(value, cap);
    }
}
