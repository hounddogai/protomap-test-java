package com.acme.finance.leasing.paymentschedule.target;

import java.util.List;

/** A rule a payment schedule claim must pass. Check returns its problems, or none. */
public interface PaymentScheduleClaimRule {
    List<String> check(PaymentScheduleClaim item);
}
