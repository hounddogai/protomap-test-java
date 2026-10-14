package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.List;

/** A rule a batched reconciliation plan must pass. Check returns its problems, or none. */
public interface BatchedReconciliationPlanRule {
    List<String> check(BatchedReconciliationPlan item);
}
