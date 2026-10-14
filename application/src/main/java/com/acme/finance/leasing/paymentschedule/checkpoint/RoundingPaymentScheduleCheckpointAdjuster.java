package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPaymentScheduleCheckpointAdjuster(double step) implements PaymentScheduleCheckpointModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PaymentScheduleCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
