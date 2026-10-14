package com.acme.finance.closeops.reconciliation.budget;

import java.util.List;

/** A rule a reconciliation summary must pass. Check returns its problems, or none. */
public interface ReconciliationSummaryRule {
    List<String> check(ReconciliationSummary item);
}
