package com.acme.finance.leasing.paymentschedule.window;

import java.util.List;

/** A rule a global payment schedule score must pass. Check returns its problems, or none. */
public interface GlobalPaymentScheduleScoreRule {
    List<String> check(GlobalPaymentScheduleScore item);
}
