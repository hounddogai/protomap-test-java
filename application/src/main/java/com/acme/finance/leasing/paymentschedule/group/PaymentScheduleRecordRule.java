package com.acme.finance.leasing.paymentschedule.group;

import java.util.List;

/** A rule a payment schedule record must pass. Check returns its problems, or none. */
public interface PaymentScheduleRecordRule {
    List<String> check(PaymentScheduleRecord item);
}
