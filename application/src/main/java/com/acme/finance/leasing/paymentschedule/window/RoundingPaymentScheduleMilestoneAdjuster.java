package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPaymentScheduleMilestoneAdjuster(double step) implements PaymentScheduleMilestoneFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PaymentScheduleMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
