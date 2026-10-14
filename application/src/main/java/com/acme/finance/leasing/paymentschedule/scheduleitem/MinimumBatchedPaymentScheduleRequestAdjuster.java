package com.acme.finance.leasing.paymentschedule.scheduleitem;

public record MinimumBatchedPaymentScheduleRequestAdjuster(
        double minimum) implements BatchedPaymentScheduleRequestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedPaymentScheduleRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
