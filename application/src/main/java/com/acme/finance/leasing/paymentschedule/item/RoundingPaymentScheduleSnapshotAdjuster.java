package com.acme.finance.leasing.paymentschedule.item;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPaymentScheduleSnapshotAdjuster(double step) implements PaymentScheduleSnapshotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PaymentScheduleSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
