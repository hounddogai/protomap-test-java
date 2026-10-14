package com.acme.finance.fpna.variance.cycle;

import java.util.List;

/** A rule a variance ledger must pass. Check returns its problems, or none. */
public interface VarianceLedgerRule {
    List<String> check(VarianceLedger item);
}
