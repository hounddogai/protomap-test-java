package com.acme.finance.investor.allocation.item;

import java.util.List;

/** A rule a manual allocation ledger must pass. Check returns its problems, or none. */
public interface ManualAllocationLedgerRule {
    List<String> check(ManualAllocationLedger item);
}
