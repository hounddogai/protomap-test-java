package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.List;

/** A rule a batched reconciliation request must pass. Check returns its problems, or none. */
public interface BatchedReconciliationRequestRule {
    List<String> check(BatchedReconciliationRequest item);
}
