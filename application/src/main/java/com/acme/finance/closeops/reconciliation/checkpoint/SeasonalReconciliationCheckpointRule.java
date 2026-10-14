package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.List;

/** A rule a seasonal reconciliation checkpoint must pass. Check returns its problems, or none. */
public interface SeasonalReconciliationCheckpointRule {
    List<String> check(SeasonalReconciliationCheckpoint item);
}
