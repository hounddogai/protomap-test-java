package com.acme.finance.closeops.reconciliation.plan;

import java.util.List;

/** A rule a reconciliation plan must pass. Check returns its problems, or none. */
public interface ReconciliationPlanRule {
    List<String> check(ReconciliationPlan item);
}
