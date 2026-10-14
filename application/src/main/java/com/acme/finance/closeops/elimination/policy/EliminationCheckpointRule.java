package com.acme.finance.closeops.elimination.policy;

import java.util.List;

/** A rule a elimination checkpoint must pass. Check returns its problems, or none. */
public interface EliminationCheckpointRule {
    List<String> check(EliminationCheckpoint item);
}
