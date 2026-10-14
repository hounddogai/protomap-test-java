package com.acme.finance.investor.allocation.variance;

import java.util.List;

/** A rule a allocation cycle must pass. Check returns its problems, or none. */
public interface AllocationCycleRule {
    List<String> check(AllocationCycle item);
}
