package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.List;

/** A rule a global reconciliation cycle must pass. Check returns its problems, or none. */
public interface GlobalReconciliationCycleRule {
    List<String> check(GlobalReconciliationCycle item);
}
