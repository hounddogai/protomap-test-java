package com.acme.finance.investor.allocation.allocationitem;

import java.util.List;

/** A rule a allocation score must pass. Check returns its problems, or none. */
public interface AllocationScoreRule {
    List<String> check(AllocationScore item);
}
