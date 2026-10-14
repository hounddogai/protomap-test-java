package com.acme.finance.leasing.lease.leaseplan;

import java.util.List;

/** A rule a scheduled lease schedule must pass. Check returns its problems, or none. */
public interface ScheduledLeaseScheduleRule {
    List<String> check(ScheduledLeaseSchedule item);
}
