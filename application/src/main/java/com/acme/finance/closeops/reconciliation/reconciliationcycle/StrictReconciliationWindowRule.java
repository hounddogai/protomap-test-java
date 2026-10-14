package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.List;

/** A rule a strict reconciliation window must pass. Check returns its problems, or none. */
public interface StrictReconciliationWindowRule {
    List<String> check(StrictReconciliationWindow item);
}
