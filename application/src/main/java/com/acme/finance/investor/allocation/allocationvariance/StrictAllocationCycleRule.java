package com.acme.finance.investor.allocation.allocationvariance;

import java.util.List;

/** A rule a strict allocation cycle must pass. Check returns its problems, or none. */
public interface StrictAllocationCycleRule {
    List<String> check(StrictAllocationCycle item);
}
