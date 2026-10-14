package com.acme.finance.leasing.lease.baseline;

import java.util.List;

/** A rule a global lease schedule must pass. Check returns its problems, or none. */
public interface GlobalLeaseScheduleRule {
    List<String> check(GlobalLeaseSchedule item);
}
