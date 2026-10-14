package com.acme.finance.cashmgmt.pool.slot;

import java.util.List;

/** A rule a manual pool assignment must pass. Check returns its problems, or none. */
public interface ManualPoolAssignmentRule {
    List<String> check(ManualPoolAssignment item);
}
