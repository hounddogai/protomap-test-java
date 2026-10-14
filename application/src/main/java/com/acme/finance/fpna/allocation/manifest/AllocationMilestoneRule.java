package com.acme.finance.fpna.allocation.manifest;

import java.util.List;

/** A rule a allocation milestone must pass. Check returns its problems, or none. */
public interface AllocationMilestoneRule {
    List<String> check(AllocationMilestone item);
}
