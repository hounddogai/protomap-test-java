package com.acme.finance.leasing.paymentschedule.preference;

import java.util.List;

/** A rule a payment schedule preference must pass. Check returns its problems, or none. */
public interface PaymentSchedulePreferenceRule {
    List<String> check(PaymentSchedulePreference item);
}
