package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.List;

/** A rule a allocation segment must pass. Check returns its problems, or none. */
public interface AllocationSegmentRule {
    List<String> check(AllocationSegment item);
}
