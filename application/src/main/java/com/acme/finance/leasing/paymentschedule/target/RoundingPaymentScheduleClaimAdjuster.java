package com.acme.finance.leasing.paymentschedule.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPaymentScheduleClaimAdjuster(double step) implements PaymentScheduleClaimStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PaymentScheduleClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
