package com.acme.finance.leasing.paymentschedule.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPaymentScheduleSlotAdjuster(double step) implements PaymentScheduleSlotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PaymentScheduleSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
