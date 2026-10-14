package com.acme.finance.fpna.allocation.estimate;

import java.util.List;

/** A rule a allocation threshold must pass. Check returns its problems, or none. */
public interface AllocationThresholdRule {
    List<String> check(AllocationThreshold item);
}
