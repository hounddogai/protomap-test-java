package com.acme.finance.leasing.paymentschedule.proposal;

public record PercentBatchedPaymentScheduleBatchAdjuster(
        double percent) implements BatchedPaymentScheduleBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedPaymentScheduleBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
