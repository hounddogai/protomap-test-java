package com.acme.finance.fpna.allocation.allocationslot;

import java.util.List;

/** A rule a capped allocation threshold must pass. Check returns its problems, or none. */
public interface CappedAllocationThresholdRule {
    List<String> check(CappedAllocationThreshold item);
}
