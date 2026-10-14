package com.acme.finance.closeops.reconciliation.agreement;

import java.util.List;

/** A rule a reconciliation tier must pass. Check returns its problems, or none. */
public interface ReconciliationTierRule {
    List<String> check(ReconciliationTier item);
}
