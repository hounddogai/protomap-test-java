package com.acme.finance.leasing.paymentschedule.draft;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPaymentScheduleDraftAdjuster(double step) implements PaymentScheduleDraftFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PaymentScheduleDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
