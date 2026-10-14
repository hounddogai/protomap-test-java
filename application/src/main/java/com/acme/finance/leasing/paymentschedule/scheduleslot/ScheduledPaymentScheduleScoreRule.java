package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.List;

/** A rule a scheduled payment schedule score must pass. Check returns its problems, or none. */
public interface ScheduledPaymentScheduleScoreRule {
    List<String> check(ScheduledPaymentScheduleScore item);
}
