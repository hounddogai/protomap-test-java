package com.acme.finance.leasing.paymentschedule.draft;

public record MinimumPaymentScheduleDraftAdjuster(double minimum) implements PaymentScheduleDraftFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentScheduleDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
