package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.List;

/** A rule a cash position ledger must pass. Check returns its problems, or none. */
public interface CashPositionLedgerRule {
    List<String> check(CashPositionLedger item);
}
