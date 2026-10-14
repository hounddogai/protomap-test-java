package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.List;

/** A rule a batched reconciliation cycle must pass. Check returns its problems, or none. */
public interface BatchedReconciliationCycleRule {
    List<String> check(BatchedReconciliationCycle item);
}
