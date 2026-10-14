package com.acme.finance.leasing.paymentschedule.agreement;

public record MinimumPaymentScheduleAgreementAdjuster(double minimum) implements PaymentScheduleAgreementFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentScheduleAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
