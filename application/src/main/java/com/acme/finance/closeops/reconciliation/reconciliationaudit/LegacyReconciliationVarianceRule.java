package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.List;

/** A rule a legacy reconciliation variance must pass. Check returns its problems, or none. */
public interface LegacyReconciliationVarianceRule {
    List<String> check(LegacyReconciliationVariance item);
}
