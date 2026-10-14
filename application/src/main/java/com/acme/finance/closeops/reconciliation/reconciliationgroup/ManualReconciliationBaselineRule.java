package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.List;

/** A rule a manual reconciliation baseline must pass. Check returns its problems, or none. */
public interface ManualReconciliationBaselineRule {
    List<String> check(ManualReconciliationBaseline item);
}
