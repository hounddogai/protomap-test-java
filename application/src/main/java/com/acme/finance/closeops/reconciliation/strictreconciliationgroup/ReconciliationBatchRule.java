package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.List;

/** A rule a reconciliation batch must pass. Check returns its problems, or none. */
public interface ReconciliationBatchRule {
    List<String> check(ReconciliationBatch item);
}
