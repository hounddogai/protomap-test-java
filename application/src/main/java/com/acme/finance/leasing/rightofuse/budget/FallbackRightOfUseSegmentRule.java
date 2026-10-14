package com.acme.finance.leasing.rightofuse.budget;

import java.util.List;

/** A rule a fallback right of use segment must pass. Check returns its problems, or none. */
public interface FallbackRightOfUseSegmentRule {
    List<String> check(FallbackRightOfUseSegment item);
}
