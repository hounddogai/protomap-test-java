package com.acme.finance.closeops.elimination.rule;

import java.util.List;

/** A rule a adaptive elimination checkpoint must pass. Check returns its problems, or none. */
public interface AdaptiveEliminationCheckpointRule {
    List<String> check(AdaptiveEliminationCheckpoint item);
}
