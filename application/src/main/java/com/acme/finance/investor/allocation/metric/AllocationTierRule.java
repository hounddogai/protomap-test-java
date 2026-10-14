package com.acme.finance.investor.allocation.metric;

import java.util.List;

/** A rule a allocation tier must pass. Check returns its problems, or none. */
public interface AllocationTierRule {
    List<String> check(AllocationTier item);
}
