package com.acme.finance.leasing.paymentschedule.request;

import java.util.List;

/** A rule a strict payment schedule request must pass. Check returns its problems, or none. */
public interface StrictPaymentScheduleRequestRule {
    List<String> check(StrictPaymentScheduleRequest item);
}
