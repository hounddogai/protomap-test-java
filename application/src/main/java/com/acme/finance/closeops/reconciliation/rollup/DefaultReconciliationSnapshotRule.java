package com.acme.finance.closeops.reconciliation.rollup;

import java.util.List;

/** A rule a default reconciliation snapshot must pass. Check returns its problems, or none. */
public interface DefaultReconciliationSnapshotRule {
    List<String> check(DefaultReconciliationSnapshot item);
}
