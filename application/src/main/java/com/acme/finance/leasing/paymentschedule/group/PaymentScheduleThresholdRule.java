package com.acme.finance.leasing.paymentschedule.group;

import java.util.List;

/** A rule a payment schedule threshold must pass. Check returns its problems, or none. */
public interface PaymentScheduleThresholdRule {
    List<String> check(PaymentScheduleThreshold item);
}
