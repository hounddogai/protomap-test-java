package com.acme.finance.closeops.reconciliation.audit;

import java.util.List;

/** A rule a reconciliation audit must pass. Check returns its problems, or none. */
public interface ReconciliationAuditRule {
    List<String> check(ReconciliationAudit item);
}
