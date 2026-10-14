package com.acme.finance.closeops.reconciliation.metric;

import java.util.List;

/** A rule a reconciliation exception must pass. Check returns its problems, or none. */
public interface ReconciliationExceptionRule {
    List<String> check(ReconciliationException item);
}
