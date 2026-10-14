package com.acme.finance.leasing.paymentschedule.baseline;

/** One step of the payment schedule batch calculation. */
public interface PaymentScheduleBatchModifier {
    String describe();

    double adjust(PaymentScheduleBatch item, double value);
}
