package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.List;

/** A rule a regional payment schedule preference must pass. Check returns its problems, or none. */
public interface RegionalPaymentSchedulePreferenceRule {
    List<String> check(RegionalPaymentSchedulePreference item);
}
