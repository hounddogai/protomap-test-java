package com.acme.finance.credit.creditline.segment;

import java.util.List;

/** A rule a weighted credit line segment must pass. Check returns its problems, or none. */
public interface WeightedCreditLineSegmentRule {
    List<String> check(WeightedCreditLineSegment item);
}
