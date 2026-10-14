package com.acme.finance.fpna.headcountplan.ledger;

import java.util.List;

/** A rule a headcount plan checkpoint must pass. Check returns its problems, or none. */
public interface HeadcountPlanCheckpointRule {
    List<String> check(HeadcountPlanCheckpoint item);
}
