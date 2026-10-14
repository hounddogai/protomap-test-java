package com.acme.finance.investor.capitalcall.callestimate;

import java.util.List;

/** A rule a capital call ledger must pass. Check returns its problems, or none. */
public interface CapitalCallLedgerRule {
    List<String> check(CapitalCallLedger item);
}
