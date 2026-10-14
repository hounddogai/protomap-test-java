package com.acme.finance.fpna.planversion.reservation;

import java.util.List;

/** A rule a plan version segment must pass. Check returns its problems, or none. */
public interface PlanVersionSegmentRule {
    List<String> check(PlanVersionSegment item);
}
