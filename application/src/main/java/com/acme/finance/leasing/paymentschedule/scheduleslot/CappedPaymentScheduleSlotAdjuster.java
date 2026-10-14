package com.acme.finance.leasing.paymentschedule.scheduleslot;

/** One step of the capped payment schedule slot calculation. */
public interface CappedPaymentScheduleSlotAdjuster {
    String describe();

    double adjust(CappedPaymentScheduleSlot item, double value);
}
