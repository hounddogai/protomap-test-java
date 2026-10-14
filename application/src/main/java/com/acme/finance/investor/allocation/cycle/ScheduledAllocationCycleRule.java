package com.acme.finance.investor.allocation.cycle;

import java.util.List;

/** A rule a scheduled allocation cycle must pass. Check returns its problems, or none. */
public interface ScheduledAllocationCycleRule {
    List<String> check(ScheduledAllocationCycle item);
}
