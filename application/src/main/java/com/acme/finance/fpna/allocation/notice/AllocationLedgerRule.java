package com.acme.finance.fpna.allocation.notice;

import java.util.List;

/** A rule a allocation ledger must pass. Check returns its problems, or none. */
public interface AllocationLedgerRule {
    List<String> check(AllocationLedger item);
}
