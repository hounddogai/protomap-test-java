package com.acme.finance.leasing.paymentschedule.score;

import java.util.List;

/** A rule a payment schedule score must pass. Check returns its problems, or none. */
public interface PaymentScheduleScoreRule {
    List<String> check(PaymentScheduleScore item);
}
