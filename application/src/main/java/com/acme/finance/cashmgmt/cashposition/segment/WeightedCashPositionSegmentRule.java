package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.List;

/** A rule a weighted cash position segment must pass. Check returns its problems, or none. */
public interface WeightedCashPositionSegmentRule {
    List<String> check(WeightedCashPositionSegment item);
}
