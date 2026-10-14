package com.acme.finance.fpna.allocation.mapping;

import java.util.List;

/** A rule a scheduled allocation profile must pass. Check returns its problems, or none. */
public interface ScheduledAllocationProfileRule {
    List<String> check(ScheduledAllocationProfile item);
}
