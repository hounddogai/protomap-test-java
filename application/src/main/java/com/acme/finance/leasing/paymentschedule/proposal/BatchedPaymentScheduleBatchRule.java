package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.List;

/** A rule a batched payment schedule batch must pass. Check returns its problems, or none. */
public interface BatchedPaymentScheduleBatchRule {
    List<String> check(BatchedPaymentScheduleBatch item);
}
