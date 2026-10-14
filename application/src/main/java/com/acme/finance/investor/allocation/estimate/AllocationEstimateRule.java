package com.acme.finance.investor.allocation.estimate;

import java.util.List;

/** A rule a allocation estimate must pass. Check returns its problems, or none. */
public interface AllocationEstimateRule {
    List<String> check(AllocationEstimate item);
}
