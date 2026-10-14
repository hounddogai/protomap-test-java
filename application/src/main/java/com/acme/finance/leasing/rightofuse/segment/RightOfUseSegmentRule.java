package com.acme.finance.leasing.rightofuse.segment;

import java.util.List;

/** A rule a right of use segment must pass. Check returns its problems, or none. */
public interface RightOfUseSegmentRule {
    List<String> check(RightOfUseSegment item);
}
