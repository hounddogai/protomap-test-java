package com.acme.finance.closeops.reconciliation.bundle;

import java.util.List;

/** A rule a lenient reconciliation baseline must pass. Check returns its problems, or none. */
public interface LenientReconciliationBaselineRule {
    List<String> check(LenientReconciliationBaseline item);
}
