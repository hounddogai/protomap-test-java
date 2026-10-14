package com.acme.finance.leasing.paymentschedule.slot;

public record PercentPaymentScheduleSlotAdjuster(double percent) implements PaymentScheduleSlotModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PaymentScheduleSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
