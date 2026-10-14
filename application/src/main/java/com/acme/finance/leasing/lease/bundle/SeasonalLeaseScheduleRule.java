package com.acme.finance.leasing.lease.bundle;

import java.util.List;

/** A rule a seasonal lease schedule must pass. Check returns its problems, or none. */
public interface SeasonalLeaseScheduleRule {
    List<String> check(SeasonalLeaseSchedule item);
}
