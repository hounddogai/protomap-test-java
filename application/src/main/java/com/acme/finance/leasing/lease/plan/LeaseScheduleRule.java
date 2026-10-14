package com.acme.finance.leasing.lease.plan;

import java.util.List;

/** A rule a lease schedule must pass. Check returns its problems, or none. */
public interface LeaseScheduleRule {
    List<String> check(LeaseSchedule item);
}
