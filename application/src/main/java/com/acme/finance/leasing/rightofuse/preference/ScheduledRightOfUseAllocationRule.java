package com.acme.finance.leasing.rightofuse.preference;

import java.util.List;

/** A rule a scheduled right of use allocation must pass. Check returns its problems, or none. */
public interface ScheduledRightOfUseAllocationRule {
    List<String> check(ScheduledRightOfUseAllocation item);
}
