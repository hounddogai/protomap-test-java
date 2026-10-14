package com.acme.finance.credit.creditline.proposal;

import java.util.List;

/** A rule a credit line segment must pass. Check returns its problems, or none. */
public interface CreditLineSegmentRule {
    List<String> check(CreditLineSegment item);
}
