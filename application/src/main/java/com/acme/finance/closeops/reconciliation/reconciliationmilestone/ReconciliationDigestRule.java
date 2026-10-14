package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.List;

/** A rule a reconciliation digest must pass. Check returns its problems, or none. */
public interface ReconciliationDigestRule {
    List<String> check(ReconciliationDigest item);
}
