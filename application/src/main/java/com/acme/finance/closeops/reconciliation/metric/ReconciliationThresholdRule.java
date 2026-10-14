package com.acme.finance.closeops.reconciliation.metric;

import java.util.List;

/** A rule a reconciliation threshold must pass. Check returns its problems, or none. */
public interface ReconciliationThresholdRule {
    List<String> check(ReconciliationThreshold item);
}
