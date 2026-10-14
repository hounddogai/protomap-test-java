package com.acme.finance.closeops.reconciliation.checkpoint;

import java.util.List;

/** A rule a reconciliation ledger must pass. Check returns its problems, or none. */
public interface ReconciliationLedgerRule {
    List<String> check(ReconciliationLedger item);
}
