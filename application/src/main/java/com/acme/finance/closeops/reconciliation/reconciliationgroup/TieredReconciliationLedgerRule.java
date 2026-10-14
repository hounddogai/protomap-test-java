package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.List;

/** A rule a tiered reconciliation ledger must pass. Check returns its problems, or none. */
public interface TieredReconciliationLedgerRule {
    List<String> check(TieredReconciliationLedger item);
}
