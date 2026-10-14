package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPaymentScheduleOverrideAdjuster(double step) implements PaymentScheduleOverrideModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PaymentScheduleOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
