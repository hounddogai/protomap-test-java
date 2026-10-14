package com.acme.finance.leasing.paymentschedule.item;

/** One step of the payment schedule snapshot calculation. */
public interface PaymentScheduleSnapshotModifier {
    String describe();

    double adjust(PaymentScheduleSnapshot item, double value);
}
