package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import java.util.List;

/** A rule a legacy reconciliation milestone must pass. Check returns its problems, or none. */
public interface LegacyReconciliationMilestoneRule {
    List<String> check(LegacyReconciliationMilestone item);
}
