package com.acme.finance.fpna.allocation.estimate;

import java.util.List;

/** A rule a allocation segment must pass. Check returns its problems, or none. */
public interface AllocationSegmentRule {
    List<String> check(AllocationSegment item);
}
