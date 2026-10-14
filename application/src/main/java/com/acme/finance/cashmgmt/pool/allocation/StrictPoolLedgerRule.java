package com.acme.finance.cashmgmt.pool.allocation;

import java.util.List;

/** A rule a strict pool ledger must pass. Check returns its problems, or none. */
public interface StrictPoolLedgerRule {
    List<String> check(StrictPoolLedger item);
}
