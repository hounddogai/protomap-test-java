package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.List;

/** A rule a payment schedule checkpoint must pass. Check returns its problems, or none. */
public interface PaymentScheduleCheckpointRule {
    List<String> check(PaymentScheduleCheckpoint item);
}
