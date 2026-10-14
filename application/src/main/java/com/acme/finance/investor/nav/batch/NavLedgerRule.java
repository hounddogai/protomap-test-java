package com.acme.finance.investor.nav.batch;

import java.util.List;

/** A rule a nav ledger must pass. Check returns its problems, or none. */
public interface NavLedgerRule {
    List<String> check(NavLedger item);
}
