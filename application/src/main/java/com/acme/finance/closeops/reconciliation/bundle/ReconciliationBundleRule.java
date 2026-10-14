package com.acme.finance.closeops.reconciliation.bundle;

import java.util.List;

/** A rule a reconciliation bundle must pass. Check returns its problems, or none. */
public interface ReconciliationBundleRule {
    List<String> check(ReconciliationBundle item);
}
