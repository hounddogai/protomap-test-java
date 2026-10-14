package com.acme.finance.leasing.paymentschedule.policy;

import java.util.List;

/** A rule a payment schedule estimate must pass. Check returns its problems, or none. */
public interface PaymentScheduleEstimateRule {
    List<String> check(PaymentScheduleEstimate item);
}
