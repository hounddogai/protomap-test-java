package com.acme.finance.closeops.reconciliation.bundle;

import java.util.List;

/** A rule a legacy reconciliation audit must pass. Check returns its problems, or none. */
public interface LegacyReconciliationAuditRule {
    List<String> check(LegacyReconciliationAudit item);
}
