package com.acme.finance.fpna.allocation.overrideitem;

import java.util.List;

/** A rule a weighted allocation entry must pass. Check returns its problems, or none. */
public interface WeightedAllocationEntryRule {
    List<String> check(WeightedAllocationEntry item);
}
