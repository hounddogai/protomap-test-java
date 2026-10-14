package com.acme.finance.closeops.reconciliation.audit;

import java.util.List;

/** A rule a reconciliation preference must pass. Check returns its problems, or none. */
public interface ReconciliationPreferenceRule {
    List<String> check(ReconciliationPreference item);
}
