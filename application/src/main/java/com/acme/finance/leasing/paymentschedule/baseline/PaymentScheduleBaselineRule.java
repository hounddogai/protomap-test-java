package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.List;

/** A rule a payment schedule baseline must pass. Check returns its problems, or none. */
public interface PaymentScheduleBaselineRule {
    List<String> check(PaymentScheduleBaseline item);
}
