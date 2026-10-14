package com.acme.finance.investor.allocation.allocationassignment;

import java.util.List;

/** A rule a fallback allocation assignment must pass. Check returns its problems, or none. */
public interface FallbackAllocationAssignmentRule {
    List<String> check(FallbackAllocationAssignment item);
}
