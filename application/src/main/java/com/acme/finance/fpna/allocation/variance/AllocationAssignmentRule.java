package com.acme.finance.fpna.allocation.variance;

import java.util.List;

/** A rule a allocation assignment must pass. Check returns its problems, or none. */
public interface AllocationAssignmentRule {
    List<String> check(AllocationAssignment item);
}
