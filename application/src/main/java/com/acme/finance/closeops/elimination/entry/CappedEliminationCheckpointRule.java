package com.acme.finance.closeops.elimination.entry;

import java.util.List;

/** A rule a capped elimination checkpoint must pass. Check returns its problems, or none. */
public interface CappedEliminationCheckpointRule {
    List<String> check(CappedEliminationCheckpoint item);
}
