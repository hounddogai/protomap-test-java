package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.List;

/** A rule a reconciliation score must pass. Check returns its problems, or none. */
public interface ReconciliationScoreRule {
    List<String> check(ReconciliationScore item);
}
