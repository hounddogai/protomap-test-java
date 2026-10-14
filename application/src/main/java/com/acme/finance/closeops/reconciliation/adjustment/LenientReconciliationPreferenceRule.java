package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.List;

/** A rule a lenient reconciliation preference must pass. Check returns its problems, or none. */
public interface LenientReconciliationPreferenceRule {
    List<String> check(LenientReconciliationPreference item);
}
