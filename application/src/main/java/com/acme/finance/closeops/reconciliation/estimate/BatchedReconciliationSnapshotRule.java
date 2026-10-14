package com.acme.finance.closeops.reconciliation.estimate;

import java.util.List;

/** A rule a batched reconciliation snapshot must pass. Check returns its problems, or none. */
public interface BatchedReconciliationSnapshotRule {
    List<String> check(BatchedReconciliationSnapshot item);
}
