package com.acme.finance.leasing.paymentschedule.checkpoint;

public record PaymentScheduleCheckpointBatchSizeOffsetAdjuster(
        double weight) implements PaymentScheduleCheckpointModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleCheckpoint item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
