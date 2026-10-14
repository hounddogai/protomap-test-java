package com.acme.finance.closeops.accrual.accrualledger;

import java.util.List;

/** A rule a capped accrual ledger must pass. Check returns its problems, or none. */
public interface CappedAccrualLedgerRule {
    List<String> check(CappedAccrualLedger item);
}
