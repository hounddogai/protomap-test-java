package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.List;

/** A rule a payment schedule exception must pass. Check returns its problems, or none. */
public interface PaymentScheduleExceptionRule {
    List<String> check(PaymentScheduleException item);
}
