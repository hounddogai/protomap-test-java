package com.acme.finance.fpna.headcountplan.assignment;

import java.util.List;

/** A rule a adaptive headcount plan checkpoint must pass. Check returns its problems, or none. */
public interface AdaptiveHeadcountPlanCheckpointRule {
    List<String> check(AdaptiveHeadcountPlanCheckpoint item);
}
