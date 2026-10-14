package com.acme.finance.leasing.paymentschedule.window;

import java.util.List;

/** A rule a payment schedule milestone must pass. Check returns its problems, or none. */
public interface PaymentScheduleMilestoneRule {
    List<String> check(PaymentScheduleMilestone item);
}
