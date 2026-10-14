package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.List;

/** A rule a payment schedule batch must pass. Check returns its problems, or none. */
public interface PaymentScheduleBatchRule {
    List<String> check(PaymentScheduleBatch item);
}
