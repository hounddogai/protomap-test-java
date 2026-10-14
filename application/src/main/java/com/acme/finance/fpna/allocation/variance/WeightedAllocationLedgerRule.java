package com.acme.finance.fpna.allocation.variance;

import java.util.List;

/** A rule a weighted allocation ledger must pass. Check returns its problems, or none. */
public interface WeightedAllocationLedgerRule {
    List<String> check(WeightedAllocationLedger item);
}
