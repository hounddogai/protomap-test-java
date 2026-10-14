package com.acme.finance.closeops.reconciliation.group;

import java.util.List;

/** A rule a reconciliation claim must pass. Check returns its problems, or none. */
public interface ReconciliationClaimRule {
    List<String> check(ReconciliationClaim item);
}
