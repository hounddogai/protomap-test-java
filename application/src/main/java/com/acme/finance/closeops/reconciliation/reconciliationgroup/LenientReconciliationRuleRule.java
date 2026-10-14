package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.List;

/** A rule a lenient reconciliation rule must pass. Check returns its problems, or none. */
public interface LenientReconciliationRuleRule {
    List<String> check(LenientReconciliationRule item);
}
