package com.acme.finance.closeops.reconciliation.threshold;

import java.util.List;

/** A rule a scheduled reconciliation cycle must pass. Check returns its problems, or none. */
public interface ScheduledReconciliationCycleRule {
    List<String> check(ScheduledReconciliationCycle item);
}
