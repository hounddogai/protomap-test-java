package com.acme.finance.leasing.paymentschedule.agreement;

/** One step of the payment schedule agreement calculation. */
public interface PaymentScheduleAgreementFactor {
    String describe();

    double adjust(PaymentScheduleAgreement item, double value);
}
