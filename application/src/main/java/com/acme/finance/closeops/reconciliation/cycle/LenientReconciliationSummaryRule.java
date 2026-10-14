package com.acme.finance.closeops.reconciliation.cycle;

import java.util.List;

/** A rule a lenient reconciliation summary must pass. Check returns its problems, or none. */
public interface LenientReconciliationSummaryRule {
    List<String> check(LenientReconciliationSummary item);
}
