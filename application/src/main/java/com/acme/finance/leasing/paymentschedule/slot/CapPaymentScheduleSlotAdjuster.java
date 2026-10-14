package com.acme.finance.leasing.paymentschedule.slot;

public record CapPaymentScheduleSlotAdjuster(double cap) implements PaymentScheduleSlotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PaymentScheduleSlot item, double value) {
        return Math.min(value, cap);
    }
}
