package com.acme.finance.closeops.reconciliation.bundle;

import java.util.List;

/** A rule a default reconciliation digest must pass. Check returns its problems, or none. */
public interface DefaultReconciliationDigestRule {
    List<String> check(DefaultReconciliationDigest item);
}
