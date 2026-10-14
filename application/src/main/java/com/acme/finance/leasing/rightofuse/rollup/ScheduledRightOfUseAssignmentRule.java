package com.acme.finance.leasing.rightofuse.rollup;

import java.util.List;

/** A rule a scheduled right of use assignment must pass. Check returns its problems, or none. */
public interface ScheduledRightOfUseAssignmentRule {
    List<String> check(ScheduledRightOfUseAssignment item);
}
