package com.acme.finance.leasing.paymentschedule.checkpoint;

public record MinimumPaymentScheduleCheckpointAdjuster(double minimum) implements PaymentScheduleCheckpointModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentScheduleCheckpoint item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
