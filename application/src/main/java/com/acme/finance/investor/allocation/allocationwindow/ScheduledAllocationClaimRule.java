package com.acme.finance.investor.allocation.allocationwindow;

import java.util.List;

/** A rule a scheduled allocation claim must pass. Check returns its problems, or none. */
public interface ScheduledAllocationClaimRule {
    List<String> check(ScheduledAllocationClaim item);
}
