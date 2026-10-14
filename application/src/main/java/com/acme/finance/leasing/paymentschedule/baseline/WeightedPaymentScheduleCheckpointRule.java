package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.List;

/** A rule a weighted payment schedule checkpoint must pass. Check returns its problems, or none. */
public interface WeightedPaymentScheduleCheckpointRule {
    List<String> check(WeightedPaymentScheduleCheckpoint item);
}
