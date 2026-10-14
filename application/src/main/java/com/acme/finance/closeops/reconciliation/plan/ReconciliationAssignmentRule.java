package com.acme.finance.closeops.reconciliation.plan;

import java.util.List;

/** A rule a reconciliation assignment must pass. Check returns its problems, or none. */
public interface ReconciliationAssignmentRule {
    List<String> check(ReconciliationAssignment item);
}
