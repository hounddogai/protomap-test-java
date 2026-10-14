package com.acme.finance.leasing.paymentschedule.scheduleslot;

/** One step of the regional payment schedule preference calculation. */
public interface RegionalPaymentSchedulePreferenceAdjuster {
    String describe();

    double adjust(RegionalPaymentSchedulePreference item, double value);
}
