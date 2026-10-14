package com.acme.finance.cashmgmt.pool.template;

import java.util.List;

/** A rule a pool ledger must pass. Check returns its problems, or none. */
public interface PoolLedgerRule {
    List<String> check(PoolLedger item);
}
