package com.acme.finance.closeops.reconciliation.plan;

import java.util.List;

/** A rule a scheduled reconciliation request must pass. Check returns its problems, or none. */
public interface ScheduledReconciliationRequestRule {
    List<String> check(ScheduledReconciliationRequest item);
}
