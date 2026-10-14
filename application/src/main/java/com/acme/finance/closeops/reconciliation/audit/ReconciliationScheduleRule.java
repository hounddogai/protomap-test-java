package com.acme.finance.closeops.reconciliation.audit;

import java.util.List;

/** A rule a reconciliation schedule must pass. Check returns its problems, or none. */
public interface ReconciliationScheduleRule {
    List<String> check(ReconciliationSchedule item);
}
