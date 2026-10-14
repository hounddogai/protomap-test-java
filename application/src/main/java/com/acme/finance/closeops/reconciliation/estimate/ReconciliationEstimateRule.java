package com.acme.finance.closeops.reconciliation.estimate;

import java.util.List;

/** A rule a reconciliation estimate must pass. Check returns its problems, or none. */
public interface ReconciliationEstimateRule {
    List<String> check(ReconciliationEstimate item);
}
