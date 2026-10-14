package com.acme.finance.leasing.renewal.schedule;

import java.util.List;

/** A rule a renewal schedule must pass. Check returns its problems, or none. */
public interface RenewalScheduleRule {
    List<String> check(RenewalSchedule item);
}
