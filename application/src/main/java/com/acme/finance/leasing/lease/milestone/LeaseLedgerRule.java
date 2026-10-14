package com.acme.finance.leasing.lease.milestone;

import java.util.List;

/** A rule a lease ledger must pass. Check returns its problems, or none. */
public interface LeaseLedgerRule {
    List<String> check(LeaseLedger item);
}
