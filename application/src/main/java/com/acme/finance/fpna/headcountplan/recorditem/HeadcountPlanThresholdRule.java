package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.List;

/** A rule a headcount plan threshold must pass. Check returns its problems, or none. */
public interface HeadcountPlanThresholdRule {
    List<String> check(HeadcountPlanThreshold item);
}
