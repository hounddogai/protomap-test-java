package com.acme.finance.fpna.headcountplan.milestone;

import java.util.List;

/** A rule a headcount plan segment must pass. Check returns its problems, or none. */
public interface HeadcountPlanSegmentRule {
    List<String> check(HeadcountPlanSegment item);
}
