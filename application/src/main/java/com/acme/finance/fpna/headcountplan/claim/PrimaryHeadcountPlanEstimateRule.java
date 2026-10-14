package com.acme.finance.fpna.headcountplan.claim;

import java.util.List;

/** A rule a primary headcount plan estimate must pass. Check returns its problems, or none. */
public interface PrimaryHeadcountPlanEstimateRule {
    List<String> check(PrimaryHeadcountPlanEstimate item);
}
