package com.acme.finance.closeops.reconciliation.group;

import java.util.List;

/** A rule a reconciliation manifest must pass. Check returns its problems, or none. */
public interface ReconciliationManifestRule {
    List<String> check(ReconciliationManifest item);
}
