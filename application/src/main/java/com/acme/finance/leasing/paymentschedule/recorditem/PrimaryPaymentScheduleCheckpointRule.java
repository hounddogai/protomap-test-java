package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.List;

/** A rule a primary payment schedule checkpoint must pass. Check returns its problems, or none. */
public interface PrimaryPaymentScheduleCheckpointRule {
    List<String> check(PrimaryPaymentScheduleCheckpoint item);
}
