package com.acme.finance.leasing.paymentschedule.schedulerequest;

import java.util.List;

/** A rule a pending payment schedule request must pass. Check returns its problems, or none. */
public interface PendingPaymentScheduleRequestRule {
    List<String> check(PendingPaymentScheduleRequest item);
}
