package com.acme.finance.leasing.paymentschedule.draft;

/** One step of the payment schedule draft calculation. */
public interface PaymentScheduleDraftFactor {
    String describe();

    double adjust(PaymentScheduleDraft item, double value);
}
