package com.acme.finance.leasing.paymentschedule.baseline;

public record PercentWeightedPaymentScheduleCheckpointAdjuster(
        double percent) implements WeightedPaymentScheduleCheckpointModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedPaymentScheduleCheckpoint item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
