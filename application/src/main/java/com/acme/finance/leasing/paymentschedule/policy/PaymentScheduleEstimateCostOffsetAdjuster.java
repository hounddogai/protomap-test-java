package com.acme.finance.leasing.paymentschedule.policy;

public record PaymentScheduleEstimateCostOffsetAdjuster(double weight) implements PaymentScheduleEstimateFactor {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleEstimate item, double value) {
        return value + item.getCost() * weight;
    }
}
