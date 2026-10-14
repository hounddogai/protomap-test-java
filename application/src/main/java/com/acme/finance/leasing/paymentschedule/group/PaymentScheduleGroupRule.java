package com.acme.finance.leasing.paymentschedule.group;

import java.util.List;

/** A rule a payment schedule group must pass. Check returns its problems, or none. */
public interface PaymentScheduleGroupRule {
    List<String> check(PaymentScheduleGroup item);
}
