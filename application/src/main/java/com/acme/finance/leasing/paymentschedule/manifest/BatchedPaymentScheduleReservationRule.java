package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.List;

/** A rule a batched payment schedule reservation must pass. Check returns its problems, or none. */
public interface BatchedPaymentScheduleReservationRule {
    List<String> check(BatchedPaymentScheduleReservation item);
}
