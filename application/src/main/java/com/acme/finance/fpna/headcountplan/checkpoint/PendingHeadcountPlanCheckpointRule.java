package com.acme.finance.fpna.headcountplan.checkpoint;

import java.util.List;

/** A rule a pending headcount plan checkpoint must pass. Check returns its problems, or none. */
public interface PendingHeadcountPlanCheckpointRule {
    List<String> check(PendingHeadcountPlanCheckpoint item);
}
