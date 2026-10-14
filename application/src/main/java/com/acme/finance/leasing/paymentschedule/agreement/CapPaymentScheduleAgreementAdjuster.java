package com.acme.finance.leasing.paymentschedule.agreement;

public record CapPaymentScheduleAgreementAdjuster(double cap) implements PaymentScheduleAgreementFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PaymentScheduleAgreement item, double value) {
        return Math.min(value, cap);
    }
}
