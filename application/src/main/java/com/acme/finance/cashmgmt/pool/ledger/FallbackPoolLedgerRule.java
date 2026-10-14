package com.acme.finance.cashmgmt.pool.ledger;

import java.util.List;

/** A rule a fallback pool ledger must pass. Check returns its problems, or none. */
public interface FallbackPoolLedgerRule {
    List<String> check(FallbackPoolLedger item);
}
