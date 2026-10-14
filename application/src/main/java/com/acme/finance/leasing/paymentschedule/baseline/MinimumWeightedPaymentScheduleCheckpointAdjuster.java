package com.acme.finance.leasing.paymentschedule.baseline;

public record MinimumWeightedPaymentScheduleCheckpointAdjuster(
        double minimum) implements WeightedPaymentScheduleCheckpointModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(WeightedPaymentScheduleCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
