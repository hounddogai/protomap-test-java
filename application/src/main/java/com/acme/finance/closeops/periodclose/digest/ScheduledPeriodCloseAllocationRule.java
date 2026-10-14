package com.acme.finance.closeops.periodclose.digest;

import java.util.List;

/** A rule a scheduled period close allocation must pass. Check returns its problems, or none. */
public interface ScheduledPeriodCloseAllocationRule {
    List<String> check(ScheduledPeriodCloseAllocation item);
}
