package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.List;

/** A rule a reconciliation adjustment must pass. Check returns its problems, or none. */
public interface ReconciliationAdjustmentRule {
    List<String> check(ReconciliationAdjustment item);
}
