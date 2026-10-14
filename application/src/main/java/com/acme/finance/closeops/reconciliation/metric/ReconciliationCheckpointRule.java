package com.acme.finance.closeops.reconciliation.metric;

import java.util.List;

/** A rule a reconciliation checkpoint must pass. Check returns its problems, or none. */
public interface ReconciliationCheckpointRule {
    List<String> check(ReconciliationCheckpoint item);
}
