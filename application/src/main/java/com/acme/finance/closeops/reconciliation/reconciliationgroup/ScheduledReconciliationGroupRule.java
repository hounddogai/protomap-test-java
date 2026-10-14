package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.List;

/** A rule a scheduled reconciliation group must pass. Check returns its problems, or none. */
public interface ScheduledReconciliationGroupRule {
    List<String> check(ScheduledReconciliationGroup item);
}
