package com.acme.finance.leasing.paymentschedule.checkpoint;

public record PercentWeightedPaymentScheduleOverrideAdjuster(
        double percent) implements WeightedPaymentScheduleOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WeightedPaymentScheduleOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
