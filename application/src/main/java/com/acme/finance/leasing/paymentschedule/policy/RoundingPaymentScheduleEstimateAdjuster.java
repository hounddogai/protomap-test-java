package com.acme.finance.leasing.paymentschedule.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPaymentScheduleEstimateAdjuster(double step) implements PaymentScheduleEstimateFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PaymentScheduleEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
