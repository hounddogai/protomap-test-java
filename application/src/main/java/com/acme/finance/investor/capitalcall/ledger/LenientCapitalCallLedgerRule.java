package com.acme.finance.investor.capitalcall.ledger;

import java.util.List;

/** A rule a lenient capital call ledger must pass. Check returns its problems, or none. */
public interface LenientCapitalCallLedgerRule {
    List<String> check(LenientCapitalCallLedger item);
}
