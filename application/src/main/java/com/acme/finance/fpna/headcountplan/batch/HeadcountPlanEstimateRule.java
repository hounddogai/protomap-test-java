package com.acme.finance.fpna.headcountplan.batch;

import java.util.List;

/** A rule a headcount plan estimate must pass. Check returns its problems, or none. */
public interface HeadcountPlanEstimateRule {
    List<String> check(HeadcountPlanEstimate item);
}
