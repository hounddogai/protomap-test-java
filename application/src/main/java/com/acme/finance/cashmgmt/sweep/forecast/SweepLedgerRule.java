package com.acme.finance.cashmgmt.sweep.forecast;

import java.util.List;

/** A rule a sweep ledger must pass. Check returns its problems, or none. */
public interface SweepLedgerRule {
    List<String> check(SweepLedger item);
}
