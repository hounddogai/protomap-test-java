package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedPaymentScheduleOverrideAdjuster(
        double step) implements WeightedPaymentScheduleOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedPaymentScheduleOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
