package com.acme.finance.fpna.allocation.checkpoint;

import java.util.List;

/** A rule a default allocation ledger must pass. Check returns its problems, or none. */
public interface DefaultAllocationLedgerRule {
    List<String> check(DefaultAllocationLedger item);
}
