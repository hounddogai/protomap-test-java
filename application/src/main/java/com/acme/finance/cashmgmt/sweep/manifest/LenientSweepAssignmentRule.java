package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.List;

/** A rule a lenient sweep assignment must pass. Check returns its problems, or none. */
public interface LenientSweepAssignmentRule {
    List<String> check(LenientSweepAssignment item);
}
