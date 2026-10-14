package com.acme.finance.cashmgmt.pool.score;

import java.util.List;

/** A rule a regional pool ledger must pass. Check returns its problems, or none. */
public interface RegionalPoolLedgerRule {
    List<String> check(RegionalPoolLedger item);
}
