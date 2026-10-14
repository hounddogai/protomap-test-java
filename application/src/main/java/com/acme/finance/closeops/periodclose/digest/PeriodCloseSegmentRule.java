package com.acme.finance.closeops.periodclose.digest;

import java.util.List;

/** A rule a period close segment must pass. Check returns its problems, or none. */
public interface PeriodCloseSegmentRule {
    List<String> check(PeriodCloseSegment item);
}
