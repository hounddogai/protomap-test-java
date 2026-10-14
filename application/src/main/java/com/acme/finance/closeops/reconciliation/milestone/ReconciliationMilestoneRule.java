package com.acme.finance.closeops.reconciliation.milestone;

import java.util.List;

/** A rule a reconciliation milestone must pass. Check returns its problems, or none. */
public interface ReconciliationMilestoneRule {
    List<String> check(ReconciliationMilestone item);
}
