package com.acme.finance.leasing.paymentschedule.proposal;

public record BatchedPaymentScheduleBatchGraceDaysOffsetAdjuster(
        double weight) implements BatchedPaymentScheduleBatchAdjuster {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(BatchedPaymentScheduleBatch item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
