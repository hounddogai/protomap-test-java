package com.acme.finance.leasing.paymentschedule.slot;

/** One step of the payment schedule slot calculation. */
public interface PaymentScheduleSlotModifier {
    String describe();

    double adjust(PaymentScheduleSlot item, double value);
}
