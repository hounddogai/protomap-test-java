package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.List;

/** A rule a reconciliation policy must pass. Check returns its problems, or none. */
public interface ReconciliationPolicyRule {
    List<String> check(ReconciliationPolicy item);
}
