package com.acme.finance.investor.allocation.assignment;

import java.util.List;

/** A rule a allocation assignment must pass. Check returns its problems, or none. */
public interface AllocationAssignmentRule {
    List<String> check(AllocationAssignment item);
}
