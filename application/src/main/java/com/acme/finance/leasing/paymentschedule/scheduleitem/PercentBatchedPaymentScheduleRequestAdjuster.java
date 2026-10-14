package com.acme.finance.leasing.paymentschedule.scheduleitem;

public record PercentBatchedPaymentScheduleRequestAdjuster(
        double percent) implements BatchedPaymentScheduleRequestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedPaymentScheduleRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
