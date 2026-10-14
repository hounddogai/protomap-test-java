package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.List;

/** A rule a scheduled payment schedule record must pass. Check returns its problems, or none. */
public interface ScheduledPaymentScheduleRecordRule {
    List<String> check(ScheduledPaymentScheduleRecord item);
}
