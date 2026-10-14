package com.acme.finance.leasing.paymentschedule.allocation;

import java.util.List;

/** A rule a adaptive payment schedule score must pass. Check returns its problems, or none. */
public interface AdaptivePaymentScheduleScoreRule {
    List<String> check(AdaptivePaymentScheduleScore item);
}
