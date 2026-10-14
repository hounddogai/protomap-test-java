package com.acme.finance.leasing.paymentschedule.item;

import java.util.List;

/** A rule a payment schedule snapshot must pass. Check returns its problems, or none. */
public interface PaymentScheduleSnapshotRule {
    List<String> check(PaymentScheduleSnapshot item);
}
