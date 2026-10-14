package com.acme.finance.cashmgmt.pool.manifest;

import java.util.List;

/** A rule a global pool assignment must pass. Check returns its problems, or none. */
public interface GlobalPoolAssignmentRule {
    List<String> check(GlobalPoolAssignment item);
}
