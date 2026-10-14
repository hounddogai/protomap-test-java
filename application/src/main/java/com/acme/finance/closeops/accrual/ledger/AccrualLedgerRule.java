package com.acme.finance.closeops.accrual.ledger;

import java.util.List;

/** A rule a accrual ledger must pass. Check returns its problems, or none. */
public interface AccrualLedgerRule {
    List<String> check(AccrualLedger item);
}
