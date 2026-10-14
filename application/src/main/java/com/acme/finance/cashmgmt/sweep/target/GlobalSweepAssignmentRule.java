package com.acme.finance.cashmgmt.sweep.target;

import java.util.List;

/** A rule a global sweep assignment must pass. Check returns its problems, or none. */
public interface GlobalSweepAssignmentRule {
    List<String> check(GlobalSweepAssignment item);
}
