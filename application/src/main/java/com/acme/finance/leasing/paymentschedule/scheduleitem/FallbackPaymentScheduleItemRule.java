package com.acme.finance.leasing.paymentschedule.scheduleitem;

import java.util.List;

/** A rule a fallback payment schedule item must pass. Check returns its problems, or none. */
public interface FallbackPaymentScheduleItemRule {
    List<String> check(FallbackPaymentScheduleItem item);
}
