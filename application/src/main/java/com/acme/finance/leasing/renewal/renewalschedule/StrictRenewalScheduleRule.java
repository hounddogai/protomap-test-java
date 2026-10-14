package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.List;

/** A rule a strict renewal schedule must pass. Check returns its problems, or none. */
public interface StrictRenewalScheduleRule {
    List<String> check(StrictRenewalSchedule item);
}
