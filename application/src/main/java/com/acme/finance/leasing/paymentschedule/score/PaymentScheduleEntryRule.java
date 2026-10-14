package com.acme.finance.leasing.paymentschedule.score;

import java.util.List;

/** A rule a payment schedule entry must pass. Check returns its problems, or none. */
public interface PaymentScheduleEntryRule {
    List<String> check(PaymentScheduleEntry item);
}
