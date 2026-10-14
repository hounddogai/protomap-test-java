package com.acme.finance.investor.capitalcall.manifest;

import java.util.List;

/** A rule a regional capital call ledger must pass. Check returns its problems, or none. */
public interface RegionalCapitalCallLedgerRule {
    List<String> check(RegionalCapitalCallLedger item);
}
