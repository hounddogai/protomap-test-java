package com.acme.finance.leasing.paymentschedule.policy;

import java.util.List;

/** A rule a payment schedule policy must pass. Check returns its problems, or none. */
public interface PaymentSchedulePolicyRule {
    List<String> check(PaymentSchedulePolicy item);
}
