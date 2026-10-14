package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.List;

/** A rule a primary headcount plan checkpoint must pass. Check returns its problems, or none. */
public interface PrimaryHeadcountPlanCheckpointRule {
    List<String> check(PrimaryHeadcountPlanCheckpoint item);
}
