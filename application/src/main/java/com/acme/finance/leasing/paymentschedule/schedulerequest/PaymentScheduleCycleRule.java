package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.List;

/** A rule a payment schedule cycle must pass. Check returns its problems, or none. */
public interface PaymentScheduleCycleRule {
    List<String> check(PaymentScheduleCycle item);
}
