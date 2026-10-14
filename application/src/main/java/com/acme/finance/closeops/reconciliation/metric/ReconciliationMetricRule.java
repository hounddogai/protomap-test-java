package com.acme.finance.closeops.reconciliation.metric;

import java.util.List;

/** A rule a reconciliation metric must pass. Check returns its problems, or none. */
public interface ReconciliationMetricRule {
    List<String> check(ReconciliationMetric item);
}
