package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedPaymentScheduleCheckpointAdjuster(
        double step) implements WeightedPaymentScheduleCheckpointModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedPaymentScheduleCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
