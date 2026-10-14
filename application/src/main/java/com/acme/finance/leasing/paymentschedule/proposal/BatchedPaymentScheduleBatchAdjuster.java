package com.acme.finance.leasing.paymentschedule.proposal;

/** One step of the batched payment schedule batch calculation. */
public interface BatchedPaymentScheduleBatchAdjuster {
    String describe();

    double adjust(BatchedPaymentScheduleBatch item, double value);
}
