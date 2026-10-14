package com.acme.finance.closeops.reconciliation.threshold;

import java.util.List;

/** A rule a reconciliation quota must pass. Check returns its problems, or none. */
public interface ReconciliationQuotaRule {
    List<String> check(ReconciliationQuota item);
}
