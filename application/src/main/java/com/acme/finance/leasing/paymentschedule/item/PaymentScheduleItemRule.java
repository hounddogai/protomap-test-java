package com.acme.finance.leasing.paymentschedule.item;

import java.util.List;

/** A rule a payment schedule item must pass. Check returns its problems, or none. */
public interface PaymentScheduleItemRule {
    List<String> check(PaymentScheduleItem item);
}
