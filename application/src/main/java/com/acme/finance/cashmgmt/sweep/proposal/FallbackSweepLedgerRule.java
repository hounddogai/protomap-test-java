package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.List;

/** A rule a fallback sweep ledger must pass. Check returns its problems, or none. */
public interface FallbackSweepLedgerRule {
    List<String> check(FallbackSweepLedger item);
}
