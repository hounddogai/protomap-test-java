package com.acme.finance.closeops.accrual.estimate;

import java.util.List;

/** A rule a accrual segment must pass. Check returns its problems, or none. */
public interface AccrualSegmentRule {
    List<String> check(AccrualSegment item);
}
