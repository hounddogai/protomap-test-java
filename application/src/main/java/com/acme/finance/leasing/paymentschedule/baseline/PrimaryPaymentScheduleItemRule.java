package com.acme.finance.leasing.paymentschedule.baseline;

import java.util.List;

/** A rule a primary payment schedule item must pass. Check returns its problems, or none. */
public interface PrimaryPaymentScheduleItemRule {
    List<String> check(PrimaryPaymentScheduleItem item);
}
