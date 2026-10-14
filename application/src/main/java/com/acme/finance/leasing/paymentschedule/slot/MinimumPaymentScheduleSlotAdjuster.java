package com.acme.finance.leasing.paymentschedule.slot;

public record MinimumPaymentScheduleSlotAdjuster(double minimum) implements PaymentScheduleSlotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentScheduleSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
